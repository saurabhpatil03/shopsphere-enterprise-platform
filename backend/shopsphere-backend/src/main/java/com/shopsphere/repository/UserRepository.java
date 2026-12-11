
package com.shopsphere.repository;

import com.shopsphere.entity.User;
import com.shopsphere.enums.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Find a user using their email address
    Optional<User> findByEmail(String email);

    // Check whether an email is already registered
    boolean existsByEmail(String email);

    // Find users by account status
    List<User> findByAccountStatus(UserStatus accountStatus);
}
