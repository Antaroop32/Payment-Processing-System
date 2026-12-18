package com.payment.payment.processing.system.service;

import com.payment.payment.processing.system.DTO.UserRegistrationRequest;
import com.payment.payment.processing.system.entity.User;
import com.payment.payment.processing.system.enums.UserStatus;
import com.payment.payment.processing.system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User createUser(UserRegistrationRequest userRegistrationRequest) {
        User user = User.builder()
                .firstName(userRegistrationRequest.firstName())
                .lastName(userRegistrationRequest.lastName())
                .email(userRegistrationRequest.email())
                .password(getPasswordEncoder(userRegistrationRequest.password()))
                .phoneNumber(userRegistrationRequest.phoneNumber())
                .createdAt(Instant.now())
                .userStatus(UserStatus.ACTIVE)
                .build();

        return userRepository.save(user);
    }

    //helper method to store encrypted password and not the actual password entered by the user
    private String getPasswordEncoder(String password) {
        return passwordEncoder.encode(password);

    }
}
