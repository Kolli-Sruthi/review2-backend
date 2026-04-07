package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Registration;
import com.klu.service.RegistrationService;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/registrations")
public class RegistrationController {

    @Autowired
    private RegistrationService service;

    // ✅ REGISTER USER
    @PostMapping("/register")
    public Registration register(@RequestBody Registration reg) {
        return service.register(reg);
    }

    // ✅ GET USER REGISTRATIONS
    @GetMapping("/user/{id}")
    public List<Registration> getByUser(@PathVariable Long id) {
        return service.getByUser(id);
    }
}