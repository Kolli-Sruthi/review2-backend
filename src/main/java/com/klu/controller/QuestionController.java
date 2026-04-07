package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Question;
import com.klu.service.QuestionService;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
@RequestMapping("/questions")
public class QuestionController {

    @Autowired
    private QuestionService service;

    @PostMapping("/ask")
    public Question ask(@RequestBody Question q) {
        return service.ask(q);
    }

    @GetMapping("/{webinarId}")
    public List<Question> get(@PathVariable Long webinarId) {
        return service.get(webinarId);
    }

    @PutMapping("/{id}")
    public Question answer(@PathVariable Long id, @RequestBody Map<String, String> data) {
        return service.answer(id, data.get("answer"));
    }
}