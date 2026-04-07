package com.klu.model;

import jakarta.persistence.*;

@Entity
public class Webinar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String date;
    private String time;
    private String createdBy;

    private String link; // 🔥 NEW

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getCreatedBy() { return createdBy; }
    public String getLink() { return link; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setDate(String date) { this.date = date; }
    public void setTime(String time) { this.time = time; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    public void setLink(String link) { this.link = link; }
}