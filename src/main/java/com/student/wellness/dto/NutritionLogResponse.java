package com.student.wellness.dto;

import java.time.LocalDate;

public class NutritionLogResponse {

    private Long id;
    private String meal;
    private Integer calories;
    private LocalDate date;
    private Long userId;

    public NutritionLogResponse() {
    }

    public NutritionLogResponse(Long id, String meal, Integer calories, LocalDate date, Long userId) {
        this.id = id;
        this.meal = meal;
        this.calories = calories;
        this.date = date;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

