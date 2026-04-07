package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.model.Question;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByWebinarId(Long webinarId);
}