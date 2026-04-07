package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.model.Webinar;

public interface WebinarRepository extends JpaRepository<Webinar, Long> {
}