package com.payment.payment.processing.system;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    private String username;
    private String address;
    private String email;
    private String phone;
    private String password;
    private String confirmPassword;
}
