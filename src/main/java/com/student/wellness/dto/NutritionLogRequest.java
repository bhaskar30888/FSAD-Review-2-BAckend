package com.student.wellness.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class NutritionLogRequest {

    @NotBlank
    private String meal;

    @NotNull
    @Min(0)
    private Integer calories;

    @NotNull
    private LocalDate date;

    @NotNull
    private Long userId;

    public NutritionLogRequest() {
    }

    public NutritionLogRequest(String meal, Integer calories, LocalDate date, Long userId) {
        this.meal = meal;
        this.calories = calories;
        this.date = date;
        this.userId = userId;
    }

    public String getMeal() {
        return meal;
    }

    public void setMeal(String meal) {
        this.meal = meal;
    }

    public Integer getCalories() {
        return calories;
    }

    public void setCalories(Integer calories) {
        this.calories = calories;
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

