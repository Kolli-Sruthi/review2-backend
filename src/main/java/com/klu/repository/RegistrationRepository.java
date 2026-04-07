package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.model.Registration;

import java.util.List;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    List<Registration> findByUserId(Long userId);
}