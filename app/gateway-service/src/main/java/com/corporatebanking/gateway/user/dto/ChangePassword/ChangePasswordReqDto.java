package com.corporatebanking.gateway.user.dto.ChangePassword;

public record ChangePasswordReqDto(
        String oldPassword,
        String newPassword
) {
}
