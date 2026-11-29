package com.tasgroup.spring_course.controller.model;

import com.tasgroup.spring_course.repository.model.CustomerEntity;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class Order {

    private Long id;

    private BigDecimal total;

    private CustomerEntity customer;
}
