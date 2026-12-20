package com.payment.payment.processing.system.DTO;

import com.payment.payment.processing.system.enums.UserStatus;

public record UserRegistrationResponse(java.util.UUID id,
                                       String firstName,
                                       String lastName,
                                       String email,
                                       String phoneNumber,
                                       UserStatus userStatus) {
}
