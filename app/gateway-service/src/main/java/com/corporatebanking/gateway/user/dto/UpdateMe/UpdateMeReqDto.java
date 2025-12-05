package com.corporatebanking.gateway.user.dto.UpdateMe;

public record UpdateMeReqDto(
        String fullname,
        String dateOfBirth,
        Integer genderId,
        Integer nationalityId,
        String phoneNumber,
        String address
) {
}
