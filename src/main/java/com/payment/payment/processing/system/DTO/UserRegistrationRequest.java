package com.payment.payment.processing.system.DTO;

import lombok.Data;


public record UserRegistrationRequest(
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String password
) {}
