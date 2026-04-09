package com.student.wellness.dto;

import java.time.Instant;
import java.time.LocalDate;

public class JournalResponse {

    private Long id;
    private String content;
    private String mood;
    private LocalDate date;
    private Instant createdAt;
    private Long userId;

    public JournalResponse() {
    }

    public JournalResponse(Long id, String content, String mood, LocalDate date, Instant createdAt, Long userId) {
        this.id = id;
        this.content = content;
        this.mood = mood;
        this.date = date;
        this.createdAt = createdAt;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}

