package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.User;
import com.klu.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    // ✅ REGISTER
    public User register(User user) {

        if (user.getName() == null || user.getName().isEmpty())
            throw new RuntimeException("Name is required");

        if (user.getEmail() == null || user.getEmail().isEmpty())
            throw new RuntimeException("Email is required");

        if (user.getPassword() == null || user.getPassword().isEmpty())
            throw new RuntimeException("Password is required");

        // 🔐 ADMIN PIN REQUIRED (CUSTOM PIN)
        if (user.getRole().equals("ADMIN")) {
            if (user.getSecurityPin() == null || user.getSecurityPin().isEmpty()) {
                throw new RuntimeException("Security PIN required for Admin");
            }
        }

        // ❌ Prevent duplicate emails
        if (repo.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        return repo.save(user);
    }

    // ✅ LOGIN
    public User login(String email, String password) {

        User user = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }

    // ✅ VERIFY ADMIN PIN
    public boolean verifyPin(String email, String pin) {
        User user = repo.findByEmail(email).orElseThrow();

        if (user.getSecurityPin() == null) return false;

        return user.getSecurityPin().equals(pin);
    }
}
