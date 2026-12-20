package com.payment.payment.processing.system.service;

import com.payment.payment.processing.system.DTO.UserRegistrationRequest;
import com.payment.payment.processing.system.DTO.UserRegistrationResponse;
import com.payment.payment.processing.system.entity.User;
import com.payment.payment.processing.system.enums.UserStatus;
import com.payment.payment.processing.system.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserRegistrationResponse createUser(UserRegistrationRequest request) {
        User user = User.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .phoneNumber(request.phoneNumber())
                .createdAt(Instant.now())
                .userStatus(UserStatus.ACTIVE)
                .build();

         userRepository.save(user);
         return new UserRegistrationResponse(user.getFirstName(), user.getLastName(),
                 user.getEmail(), user.getPhoneNumber(), user.getUserStatus());
    }
}
