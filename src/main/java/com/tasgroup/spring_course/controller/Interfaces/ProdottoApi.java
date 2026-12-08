package com.tasgroup.spring_course.controller.Interfaces;

import com.tasgroup.spring_course.controller.model.CreateProdottoRequest;
import com.tasgroup.spring_course.controller.model.GetProdottoResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface ProdottoApi {
    ResponseEntity<GetProdottoResponse> createProdotto(@Valid @RequestBody CreateProdottoRequest request);

    ResponseEntity<GetProdottoResponse> getProdottoById(@PathVariable Long id);

    ResponseEntity<List<GetProdottoResponse>> getProdotti();
}
