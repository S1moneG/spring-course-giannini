package com.tasgroup.spring_course.controller;

import com.tasgroup.spring_course.controller.Interfaces.ProdottoApi;
import com.tasgroup.spring_course.controller.model.CreateProdottoRequest;
import com.tasgroup.spring_course.controller.model.GetProdottoResponse;
import com.tasgroup.spring_course.service.ProdottoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/prodotti")
@RequiredArgsConstructor
@Tag(name = "Prodotti Controller", description = "Controller con endpoint dedicati alla gestione dei prodotti")
public class ProdottoController implements ProdottoApi {

    private final ProdottoService prodottoService;

    @PostMapping
    @Override
    public ResponseEntity<GetProdottoResponse> createProdotto(CreateProdottoRequest request) {
        GetProdottoResponse prodottoResponse = prodottoService.createProdotto(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(prodottoResponse);
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<GetProdottoResponse> getProdottoById(Long id) {
        GetProdottoResponse prodottoResponse = prodottoService.getProdottoById(id);
        return ResponseEntity.status(HttpStatus.OK).body(prodottoResponse);
    }

    @GetMapping
    @Override
    public ResponseEntity<List<GetProdottoResponse>> getProdotti() {
        List<GetProdottoResponse> prodottoResponseList = prodottoService.getProdotti();
        return ResponseEntity.status(HttpStatus.OK).body(prodottoResponseList);
    }
}