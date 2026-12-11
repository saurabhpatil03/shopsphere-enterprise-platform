
package com.shopsphere.dto.response;

import com.shopsphere.enums.UserStatus;

import java.time.Instant;

public record UserResponse(

        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        UserStatus accountStatus,
        Instant createdAt

) {
}
