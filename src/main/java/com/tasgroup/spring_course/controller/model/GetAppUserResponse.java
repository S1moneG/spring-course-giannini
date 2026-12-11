package com.tasgroup.spring_course.controller.model;

import lombok.Data;

@Data
public class GetAppUserResponse {
    private String id;
    private String username;
    private String password;
    private String role;
    private Boolean enabled;
}
