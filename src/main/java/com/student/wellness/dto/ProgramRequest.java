package com.student.wellness.dto;

import jakarta.validation.constraints.NotBlank;

public class ProgramRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String description;

    @NotBlank
    private String schedule;

    public ProgramRequest() {
    }

    public ProgramRequest(String name, String description, String schedule) {
        this.name = name;
        this.description = description;
        this.schedule = schedule;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }
}

