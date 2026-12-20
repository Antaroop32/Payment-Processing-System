package com.payment.payment.processing.system.controller;

import com.payment.payment.processing.system.DTO.UserRegistrationRequest;
import com.payment.payment.processing.system.DTO.UserResponse;
import com.payment.payment.processing.system.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequestMapping("/api/v1/")
@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/users/register")
    public ResponseEntity<UserResponse> registerUser(@RequestBody UserRegistrationRequest userRegistrationRequest) {
        UserResponse userRegistrationResponse = userService.createUser(userRegistrationRequest);
        return new ResponseEntity<>(userRegistrationResponse, HttpStatus.CREATED);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable UUID id) {
        return ResponseEntity.of(userService.getUserById(id));
    }
}
