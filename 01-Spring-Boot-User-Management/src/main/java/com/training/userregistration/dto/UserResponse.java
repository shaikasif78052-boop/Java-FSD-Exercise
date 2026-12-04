package com.training.userregistration.dto;

/**
 * Public API representation. Password is intentionally excluded.
 */
public record UserResponse(
        Integer id,
        String firstName,
        String lastName,
        String email,
        String mobileNumber
) {
}
