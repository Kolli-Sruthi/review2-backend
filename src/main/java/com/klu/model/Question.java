package com.klu.model;

import jakarta.persistence.*;

@Entity
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long webinarId;
    private Long userId;
    private String question;
    private String answer;

    public Long getId() { return id; }
    public Long getWebinarId() { return webinarId; }
    public Long getUserId() { return userId; }
    public String getQuestion() { return question; }
    public String getAnswer() { return answer; }

    public void setWebinarId(Long webinarId) { this.webinarId = webinarId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setQuestion(String question) { this.question = question; }
    public void setAnswer(String answer) { this.answer = answer; }
}