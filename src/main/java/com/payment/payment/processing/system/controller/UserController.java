package com.payment.payment.processing.system.controller;

import com.payment.payment.processing.system.DTO.UserRegistrationRequest;
import com.payment.payment.processing.system.DTO.UserRegistrationResponse;
import com.payment.payment.processing.system.entity.User;
import com.payment.payment.processing.system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/")
@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/users/register")
    public ResponseEntity<UserRegistrationResponse> registerUser(@RequestBody UserRegistrationRequest userRegistrationRequest) {
        UserRegistrationResponse userRegistrationResponse = userService.createUser(userRegistrationRequest);
        return new ResponseEntity<>(userRegistrationResponse, HttpStatus.CREATED);
    }
}
