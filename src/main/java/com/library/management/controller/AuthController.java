package com.library.management.controller;

import com.library.management.dto.LoginRequest;
import com.library.management.entity.User;
import com.library.management.service.UserService;
import com.library.management.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication", description = "User Authentication APIs")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    // Register User
    @Operation(summary = "Register a new user")
    @PostMapping("/register")
    public User register(@RequestBody User user) {

        System.out.println("===== REGISTER API HIT =====");
        System.out.println("Username = " + user.getUsername());

        return userService.saveUser(user);
    }

    // Login User
    @Operation(summary = "Login and get JWT token")
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        Optional<User> user = userService.findByUsername(request.getUsername());

        if (user.isEmpty()) {
            return "User not found!";
        }

        if (!user.get().getPassword().equals(request.getPassword())) {
            return "Invalid password!";
        }

        return jwtUtil.generateToken(user.get().getUsername());
    }
}