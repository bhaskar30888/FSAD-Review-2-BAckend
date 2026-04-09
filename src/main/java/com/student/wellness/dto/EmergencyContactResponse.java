package com.student.wellness.dto;

public class EmergencyContactResponse {

    private Long id;
    private String name;
    private String phone;
    private String relation;

    public EmergencyContactResponse() {
    }

    public EmergencyContactResponse(Long id, String name, String phone, String relation) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.relation = relation;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRelation() {
        return relation;
    }

    public void setRelation(String relation) {
        this.relation = relation;
    }
}

