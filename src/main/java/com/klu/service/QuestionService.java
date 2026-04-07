package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Question;
import com.klu.repository.QuestionRepository;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository repo;

    public Question ask(Question q) {
        return repo.save(q);
    }

    public List<Question> get(Long webinarId) {
        return repo.findByWebinarId(webinarId);
    }

    public Question answer(Long id, String answer) {
        Question q = repo.findById(id).orElseThrow();
        q.setAnswer(answer);
        return repo.save(q);
    }
}