package com.codegym.demo.dto;

public class CreatDepartmentDTO {

    private String name;

    public CreatDepartmentDTO() {
    }
    public CreatDepartmentDTO( String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {}
}
