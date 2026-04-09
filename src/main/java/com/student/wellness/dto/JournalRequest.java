package com.student.wellness.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class JournalRequest {

    @NotBlank
    private String content;

    @NotBlank
    private String mood;

    @NotNull
    private LocalDate date;

    @NotNull
    private Long userId;

    public JournalRequest() {
    }

    public JournalRequest(String content, String mood, LocalDate date, Long userId) {
        this.content = content;
        this.mood = mood;
        this.date = date;
        this.userId = userId;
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

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}

