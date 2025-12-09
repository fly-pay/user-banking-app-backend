package com.corporatebanking.account.service;

import com.corporatebanking.account.dto.AccountDto;
import com.corporatebanking.account.proto.*;
import com.corporatebanking.account.repository.AccountRepository;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@GrpcService
public class AccountService extends AccountServiceGrpc.AccountServiceImplBase {

    private static final Logger logger = LoggerFactory.getLogger(AccountService.class);

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public void getAllAccounts(GetAllAccountsRequest request,
                               StreamObserver<GetAllAccountsResponse> responseObserver) {
        try {
            logger.info("Received request to get all accounts");
            List<AccountDto> accounts = accountRepository.findAll();

            GetAllAccountsResponse.Builder responseBuilder = GetAllAccountsResponse.newBuilder();

            accounts.forEach(accountDto -> {
                AccountProto accountProto = convertToProto(accountDto);
                responseBuilder.addAccounts(accountProto);
            });

            responseObserver.onNext(responseBuilder.build());
            responseObserver.onCompleted();
            logger.info("Successfully returned {} accounts", accounts.size());

        } catch (Exception e) {
            logger.error("Error getting all accounts", e);
            responseObserver.onError(
                    Status.INTERNAL
                            .withDescription("Failed to retrieve accounts: " + e.getMessage())
                            .asRuntimeException()
            );
        }
    }

    @Override
    public void getAccountById(GetAccountByIdRequest request,
                               StreamObserver<GetAccountByIdResponse> responseObserver) {
        try {
            String accountId = request.getAccountId();
            logger.info("Received request to get account with ID: {}", accountId);

            AccountDto accountDto = accountRepository.findById(accountId)
                    .orElseThrow(() -> new RuntimeException("Account not found with id: " + accountId));

            GetAccountByIdResponse response = GetAccountByIdResponse.newBuilder()
                    .setAccount(convertToProto(accountDto))
                    .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();
            logger.info("Successfully returned account: {}", accountId);

        } catch (RuntimeException e) {
            logger.warn("Account not found: {}", e.getMessage());
            responseObserver.onError(
                    Status.NOT_FOUND
                            .withDescription(e.getMessage())
                            .asRuntimeException()
            );
        } catch (Exception e) {
            logger.error("Error getting account by ID", e);
            responseObserver.onError(
                    Status.INTERNAL
                            .withDescription("Failed to retrieve account: " + e.getMessage())
                            .asRuntimeException()
            );
        }
    }

    private AccountProto convertToProto(AccountDto accountDto) {
        return AccountProto.newBuilder()
                .setAccountId(accountDto.accountId())
                .setAccountNumber(accountDto.accountNumber())
                .setAccountType(accountDto.accountType())
                .setBalance(accountDto.balance().toString())
                .setCurrency(accountDto.currency())
                .setCustomerId(accountDto.customerId())
                .setCustomerName(accountDto.customerName())
                .setStatus(accountDto.status())
                .setCreatedAt(accountDto.createdAt().toString())
                .setUpdatedAt(accountDto.updatedAt().toString())
                .build();
    }
}