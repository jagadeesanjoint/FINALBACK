package com.fidelity.mts.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.fidelity.mts.dto.LoginRequest;
import com.fidelity.mts.dto.LoginResponse;
import com.fidelity.mts.entity.User;
import com.fidelity.mts.repo.UserRepository;
import java.util.Optional;

@RestController
@RequestMapping("/auth")

public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        // 1. Find User
        Optional<User> userOp = userRepo.findByUsername(request.getUsername());

        if (userOp.isPresent()) {
            User user = userOp.get();

            // 2. Check Password
            if (user.getPassword().equals(request.getPassword())) {

                // --- FIX FOR 500 ERROR IS HERE ---
                Long accId = null;
                if (user.getAccount() != null) {
                    accId = user.getAccount().getId();
                } else {
                    // If no account is linked, we send 0 or null
                    System.out.println("User " + user.getUsername() + " has no account linked!");
                    accId = 0L;
                }
                // ---------------------------------

                return ResponseEntity.ok(new LoginResponse(user.getId(), user.getUsername(), accId));
            }
        }
        return ResponseEntity.status(401).body("Invalid Username or Password");
    }
}