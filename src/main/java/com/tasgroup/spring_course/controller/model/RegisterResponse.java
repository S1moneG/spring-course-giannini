package com.tasgroup.spring_course.controller.model;

import lombok.Data;

@Data
public class RegisterResponse {
    private String username;
    private String role;
    private Boolean enabled;
}
