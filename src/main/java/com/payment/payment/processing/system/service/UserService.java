package com.payment.payment.processing.system.service;

import com.payment.payment.processing.system.DTO.UserRegistrationRequest;
import com.payment.payment.processing.system.DTO.UserResponse;
import com.payment.payment.processing.system.entity.User;
import com.payment.payment.processing.system.enums.UserStatus;
import com.payment.payment.processing.system.exception.DuplicateUserException;
import com.payment.payment.processing.system.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse createUser(UserRegistrationRequest request) {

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

    public Optional<UserResponse> getUserById(UUID id) {
        return userRepository.findById(id)
                .map(this::mapToResponse);
    }

    private void duplicateUser(UserRegistrationRequest request) {

        if (userRepository.existsByEmail(request.email()) || userRepository.existsByPhoneNumber(request.phoneNumber())) {
            log.info("Duplicate user registration attempt");
            throw new DuplicateUserException("User with the provided email or phone number already exists");
        }
    }

    private UserResponse mapToResponse(User savedUser) {
        return new UserResponse(savedUser.getId(),
                savedUser.getFirstName(),
                savedUser.getLastName(),
                savedUser.getEmail(), savedUser.getPhoneNumber(), savedUser.getUserStatus());
    }
}
