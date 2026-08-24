package com.soohyun.nutrition_api.controller;

import com.soohyun.nutrition_api.exception.UserNotFoundException;
import com.soohyun.nutrition_api.model.User;
import com.soohyun.nutrition_api.service.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@SecurityRequirement(name = "bearerAuth")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }
//    TODO: If an ADMIN role is ever added, reimplement and use pageable instead of list
//    @GetMapping
//    List<User> all() {
//        return userService.getAllUsers();
//    }

    @GetMapping("/{id}")
    User one(@PathVariable UUID id, @AuthenticationPrincipal User currentUser) {
        User existingUser = userService.getUserById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        if (!existingUser.getId().equals(currentUser.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not authorized to perform this action");
        }

        return existingUser;
    }

    @PatchMapping("/{id}")
    User updateUser(@PathVariable UUID id, @RequestBody User updatedUser, @AuthenticationPrincipal User currentUser) {
        User existingUser = userService.getUserById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        if (!existingUser.getId().equals(currentUser.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not authorized to perform this action");
        }

        return userService.updateUser(id, updatedUser);
    }

    @DeleteMapping("/{id}")
    void deleteUser(@PathVariable UUID id, @AuthenticationPrincipal User currentUser) {
        User existingUser = userService.getUserById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        if (!existingUser.getId().equals(currentUser.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not authorized to perform this action");
        }

        userService.deleteUser(id);
    }
}
