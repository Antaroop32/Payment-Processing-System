package com.payment.payment.processing.system.DTO;

import com.payment.payment.processing.system.enums.UserStatus;


public record UserRegistrationResponse(String firstName,
                                       String lastName,
                                       String email,
                                       String phoneNumber,
                                       UserStatus userStatus) {}
