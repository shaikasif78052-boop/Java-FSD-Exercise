package com.training.userregistration.service;

import com.training.userregistration.dto.RegisterRequest;
import com.training.userregistration.dto.UpdateUserRequest;
import com.training.userregistration.dto.UserResponse;
import com.training.userregistration.exception.DuplicateEmailException;
import com.training.userregistration.exception.ResourceNotFoundException;
import com.training.userregistration.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class UserService {
    /*
     * This exercise intentionally uses ArrayList instead of a database,
     * matching the supplied guide. Data is lost when the app restarts.
     */
    private final List<User> users = new ArrayList<>();
    private final PasswordEncoder passwordEncoder;
    private int nextId = 1;

    public UserService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse register(RegisterRequest request) {
        String normalizedEmail = normalizeEmail(request.getEmail());
        ensureEmailAvailable(normalizedEmail, null);

        User user = new User(
                nextId++,
                request.getFirstName().trim(),
                request.getLastName().trim(),
                normalizedEmail,
                passwordEncoder.encode(request.getPassword()),
                request.getMobileNumber()
        );
        users.add(user);
        return toResponse(user);
    }

    public List<UserResponse> getAllUsers() {
        return users.stream().map(this::toResponse).toList();
    }

    public UserResponse getUserById(Integer id) {
        return toResponse(findUser(id));
    }

    public UserResponse updateUser(Integer id, UpdateUserRequest request) {
        User user = findUser(id);
        String normalizedEmail = normalizeEmail(request.getEmail());
        ensureEmailAvailable(normalizedEmail, id);

        user.setFirstName(request.getFirstName().trim());
        user.setLastName(request.getLastName().trim());
        user.setEmail(normalizedEmail);
        user.setMobileNumber(request.getMobileNumber());
        return toResponse(user);
    }

    public void deleteUser(Integer id) {
        users.remove(findUser(id));
    }

    private User findUser(Integer id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
    }

    private void ensureEmailAvailable(String email, Integer excludedUserId) {
        boolean duplicate = users.stream().anyMatch(user ->
                user.getEmail().equalsIgnoreCase(email)
                        && !user.getId().equals(excludedUserId));
        if (duplicate) {
            throw new DuplicateEmailException("Email is already registered: " + email);
        }
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getMobileNumber()
        );
    }
}
