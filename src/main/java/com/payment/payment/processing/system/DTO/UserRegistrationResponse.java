package com.payment.payment.processing.system.DTO;

import com.payment.payment.processing.system.enums.UserStatus;
import lombok.Data;

@Data
public class UserRegistrationResponse {

    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private UserStatus userStatus;
}
