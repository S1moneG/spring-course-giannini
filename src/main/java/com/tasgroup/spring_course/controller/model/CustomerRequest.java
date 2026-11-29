package com.tasgroup.spring_course.controller.model;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class CustomerRequest {

    private Long id;

    private String name;

    private List<Order> orders = new ArrayList<>();
}
