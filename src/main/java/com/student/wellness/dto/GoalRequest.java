package com.student.wellness.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class GoalRequest {

    @NotBlank
    private String title;

    @NotNull
    private LocalDate targetDate;

    @NotBlank
    private String status;

    @NotNull
    @Min(0)
    private Integer progress;

    @NotNull
    private Long userId;

    public GoalRequest() {
    }

    public GoalRequest(String title, LocalDate targetDate, String status, Integer progress, Long userId) {
        this.title = title;
        this.targetDate = targetDate;
        this.status = status;
        this.progress = progress;
        this.userId = userId;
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

