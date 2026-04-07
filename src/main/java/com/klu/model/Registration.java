package com.klu.model;

import jakarta.persistence.*;

@Entity
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long webinarId;

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getWebinarId() {
        return webinarId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setWebinarId(Long webinarId) {
        this.webinarId = webinarId;
    }
}