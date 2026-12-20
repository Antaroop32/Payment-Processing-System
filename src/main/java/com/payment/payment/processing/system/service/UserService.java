package com.payment.payment.processing.system.service;

import com.payment.payment.processing.system.DTO.UserRegistrationRequest;
import com.payment.payment.processing.system.DTO.UserRegistrationResponse;
import com.payment.payment.processing.system.entity.User;
import com.payment.payment.processing.system.enums.UserStatus;
import com.payment.payment.processing.system.exception.DuplicateUserException;
import com.payment.payment.processing.system.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Slf4j
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserRegistrationResponse createUser(UserRegistrationRequest request) {

        duplicateUser(request);

        User user = User.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .phoneNumber(request.phoneNumber())
                .createdAt(Instant.now())
                .userStatus(UserStatus.ACTIVE)
                .build();

        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }

    private void duplicateUser(UserRegistrationRequest request) {

        if (userRepository.existsByEmail(request.email()) || userRepository.existsByPhoneNumber(request.phoneNumber())) {
            log.info("Duplicate user registration attempt");
            throw new DuplicateUserException("User with the provided email or phone number already exists");
        }
    }

    private UserRegistrationResponse mapToResponse(User savedUser) {
        return new UserRegistrationResponse(savedUser.getId(),
                savedUser.getFirstName(),
                savedUser.getLastName(),
                savedUser.getEmail(), savedUser.getPhoneNumber(), savedUser.getUserStatus());
    }
}
