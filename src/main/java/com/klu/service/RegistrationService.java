package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Registration;
import com.klu.repository.RegistrationRepository;

import java.util.List;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository repo;

    public Registration register(Registration reg) {
        return repo.save(reg);
    }

    public List<Registration> getByUser(Long userId) {
        return repo.findByUserId(userId);
    }
}