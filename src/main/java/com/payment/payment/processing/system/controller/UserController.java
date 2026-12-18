package com.payment.payment.processing.system.controller;

import com.payment.payment.processing.system.DTO.UserRegistrationRequest;
import com.payment.payment.processing.system.DTO.UserRegistrationResponse;
import com.payment.payment.processing.system.entity.User;
import com.payment.payment.processing.system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/")
@RestController
public class UserController {

    private final UserService userService;
    private final UserRegistrationRequest userRegistrationRequest;
    private final UserRegistrationResponse userRegistrationResponse;

    @Autowired
    public UserController(UserService userService, UserRegistrationRequest userRegistrationRequest, UserRegistrationResponse userRegistrationResponse) {
        this.userService = userService;
        this.userRegistrationRequest = userRegistrationRequest;
        this.userRegistrationResponse = new UserRegistrationResponse();
    }

    @PostMapping("/users/register")
    public ResponseEntity<UserRegistrationResponse> registerUser(UserRegistrationRequest userRegistrationRequest) {

        User createdUser =  userService.createUser(userRegistrationRequest);
        return new ResponseEntity<>(this.userRegistrationResponse, HttpStatus.CREATED);
    }


}
