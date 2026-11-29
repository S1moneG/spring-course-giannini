package com.tasgroup.spring_course.service;

import com.tasgroup.spring_course.controller.model.Product2Request;
import com.tasgroup.spring_course.controller.model.Product2Response;
import com.tasgroup.spring_course.repository.Product2Repository;
import com.tasgroup.spring_course.repository.model.Product2Entity;
import com.tasgroup.spring_course.service.mapper.Product2Mapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class Product2Service {

    private final Product2Repository productRepository;
    private final Product2Mapper productMapper;

    public Product2Service(Product2Repository productRepository,
                           Product2Mapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Transactional
    public Product2Response create(Product2Request request) {
        Product2Entity product = productMapper.toEntity(request);

        Product2Entity savedProduct = productRepository.save(product);

        return productMapper.toResponse(savedProduct);
    }

    @Transactional(readOnly = true)
    public List<Product2Response> findAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    @Cacheable(value = "products", key = "#id")
    @Transactional(readOnly = true)
    public Product2Response findById(Long id) {
        Product2Entity product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return productMapper.toResponse(product);
    }

    @CachePut(value = "products", key = "#id")
    @Transactional
    public Product2Response update(Long id, Product2Request request) {
        Product2Entity product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setCategory(request.category());
        product.setBrand(request.brand());

        Product2Entity updatedProduct = productRepository.save(product);

        return productMapper.toResponse(updatedProduct);
    }

    @CacheEvict(value = "products", key = "#id")
    @Transactional
    public void delete(Long id) {
        productRepository.deleteById(id);
    }
}