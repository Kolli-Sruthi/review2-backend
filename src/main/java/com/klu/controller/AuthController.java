package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.User;
import com.klu.service.UserService;

import java.util.Map;

@RestController
@CrossOrigin
public class AuthController {

    @Autowired
    private UserService service;

    // ✅ REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public User login(@RequestBody Map<String, String> data) {
        return service.login(data.get("email"), data.get("password"));
    }

    // ✅ VERIFY PIN
    @PostMapping("/verify-pin")
    public boolean verifyPin(@RequestBody Map<String, String> data) {
        return service.verifyPin(data.get("email"), data.get("pin"));
    }
}