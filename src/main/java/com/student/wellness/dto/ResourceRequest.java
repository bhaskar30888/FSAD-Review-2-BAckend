package com.student.wellness.dto;

import jakarta.validation.constraints.NotBlank;

public class ResourceRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String description;

    @NotBlank
    private String type;

    public ResourceRequest() {
    }

    public ResourceRequest(String title, String description, String type) {
        this.title = title;
        this.description = description;
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

