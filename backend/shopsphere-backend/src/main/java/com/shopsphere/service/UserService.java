
package com.shopsphere.service;

import com.shopsphere.dto.request.RegisterUserRequest;
import com.shopsphere.dto.response.UserResponse;
import com.shopsphere.entity.User;
import com.shopsphere.enums.UserStatus;
import com.shopsphere.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.shopsphere.exception.EmailAlreadyRegisteredException;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register a new customer
    @Transactional
    public UserResponse registerUser(RegisterUserRequest request) {

        // 1. Normalize email
        String normalizedEmail =
                request.email().trim().toLowerCase(Locale.ROOT);

        // 2. Check for duplicate email
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new EmailAlreadyRegisteredException(
                    "An account with this email already exists"
            );
        }

        // 3. Hash the password
        String encodedPassword =
                passwordEncoder.encode(request.password());

        // 4. Create User entity
        User user = new User(
                request.firstName().trim(),
                request.lastName().trim(),
                normalizedEmail,
                encodedPassword,
                request.phone()
        );

        // 5. Save user in PostgreSQL
        User savedUser = userRepository.save(user);

        // 6. Convert entity into safe response DTO
        return new UserResponse(
                savedUser.getId(),
                savedUser.getFirstName(),
                savedUser.getLastName(),
                savedUser.getEmail(),
                savedUser.getPhone(),
                savedUser.getAccountStatus(),
                savedUser.getCreatedAt()
        );
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(
                email.trim().toLowerCase(Locale.ROOT)
        );
    }

    public boolean isEmailRegistered(String email) {
        return userRepository.existsByEmail(
                email.trim().toLowerCase(Locale.ROOT)
        );
    }

    public List<User> findByAccountStatus(UserStatus accountStatus) {
        return userRepository.findByAccountStatus(accountStatus);
    }
}
