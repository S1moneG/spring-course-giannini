package com.tasgroup.spring_course.service.mapper;

import com.tasgroup.spring_course.controller.model.Product2Request;
import com.tasgroup.spring_course.controller.model.Product2Response;
import com.tasgroup.spring_course.repository.model.Product2Entity;
import org.springframework.stereotype.Component;

@Component
public class Product2Mapper {

    public Product2Entity toEntity(Product2Request request) {
        Product2Entity product = new Product2Entity();

        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setCategory(request.category());
        product.setBrand(request.brand());

        return product;
    }

    public Product2Response toResponse(Product2Entity product) {
        return new Product2Response(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory(),
                product.getBrand()
        );
    }
}