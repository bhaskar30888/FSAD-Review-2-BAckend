package com.student.wellness.dto;

import java.time.LocalDate;

public class GoalResponse {

    private Long id;
    private String title;
    private LocalDate targetDate;
    private String status;
    private Integer progress;
    private Long userId;

    public GoalResponse() {
    }

    public GoalResponse(Long id, String title, LocalDate targetDate, String status, Integer progress, Long userId) {
        this.id = id;
        this.title = title;
        this.targetDate = targetDate;
        this.status = status;
        this.progress = progress;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getTargetDate() {
        return targetDate;
    }

    public void setTargetDate(LocalDate targetDate) {
        this.targetDate = targetDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getProgress() {
        return progress;
    }

    public void setProgress(Integer progress) {
        this.progress = progress;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}

