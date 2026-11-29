package com.tasgroup.spring_course.controller;

import com.tasgroup.spring_course.controller.model.Product2Request;
import com.tasgroup.spring_course.controller.model.Product2Response;
import com.tasgroup.spring_course.service.Product2Service;
import com.tasgroup.spring_course.service.ProductAsyncService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/products")
public class Product2Controller {

    private static final Logger log = LoggerFactory.getLogger(Product2Controller.class);

    private final Product2Service productService;
    private final ProductAsyncService productAsyncService;

    public Product2Controller(Product2Service productService,
                              ProductAsyncService productAsyncService) {
        this.productService = productService;
        this.productAsyncService = productAsyncService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product2Response create(@Valid @RequestBody Product2Request request) {
        return productService.create(request);
    }

    @GetMapping
    public List<Product2Response> findAll() {
        return productService.findAll();
    }

    @GetMapping("/{id}")
    public Product2Response findById(@PathVariable Long id) {
        return productService.findById(id);
    }

    @PutMapping("/{id}")
    public Product2Response update(
            @PathVariable Long id,
            @Valid @RequestBody Product2Request request) {
        return productService.update(id, request);
    }

    @GetMapping("/{id}/async")
    public CompletableFuture<Product2Response> findByIdAsync(
            @PathVariable Long id) {

        log.info("CONTROLLER START - thread={}", Thread.currentThread().getName());

        CompletableFuture<Product2Response> future = productAsyncService.findById(id);

        log.info("CONTROLLER END - thread={}", Thread.currentThread().getName());

        return future;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }
}