package com.training.userregistration.service;

import com.training.userregistration.dto.RegisterRequest;
import com.training.userregistration.dto.UpdateUserRequest;
import com.training.userregistration.dto.UserResponse;
import com.training.userregistration.exception.DuplicateEmailException;
import com.training.userregistration.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {
    private UserService service;

    @BeforeEach
    void setUp() {
        service = new UserService(new BCryptPasswordEncoder());
    }

    @Test
    void registerStoresUserAndDoesNotExposePassword() {
        UserResponse response = service.register(validRequest());
        assertEquals(1, response.id());
        assertEquals("arun@example.com", response.email());
        assertFalse(response.toString().contains("StrongPass123"));
    }

    @Test
    void duplicateEmailIsRejectedIgnoringCase() {
        service.register(validRequest());
        RegisterRequest duplicate = validRequest();
        duplicate.setEmail("ARUN@example.com");
        assertThrows(DuplicateEmailException.class, () -> service.register(duplicate));
    }

    @Test
    void updateChangesProfile() {
        UserResponse created = service.register(validRequest());
        UpdateUserRequest update = new UpdateUserRequest();
        update.setFirstName("Arun Raj");
        update.setLastName("Kumar");
        update.setEmail("arun@example.com");
        update.setMobileNumber("9876543211");

        UserResponse updated = service.updateUser(created.id(), update);
        assertEquals("Arun Raj", updated.firstName());
        assertEquals("9876543211", updated.mobileNumber());
    }

    @Test
    void unknownIdProducesNotFound() {
        assertThrows(ResourceNotFoundException.class, () -> service.getUserById(999));
    }

    @Test
    void deleteRemovesUser() {
        UserResponse created = service.register(validRequest());
        service.deleteUser(created.id());
        assertTrue(service.getAllUsers().isEmpty());
    }

    private RegisterRequest validRequest() {
        RegisterRequest request = new RegisterRequest();
        request.setFirstName("Arun");
        request.setLastName("Kumar");
        request.setEmail("Arun@Example.com");
        request.setPassword("StrongPass123");
        request.setMobileNumber("9876543210");
        return request;
    }
}
