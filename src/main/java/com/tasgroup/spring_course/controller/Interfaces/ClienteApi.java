package com.tasgroup.spring_course.controller.Interfaces;

import com.tasgroup.spring_course.controller.model.CreateClienteRequest;
import com.tasgroup.spring_course.controller.model.GetClienteResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface ClienteApi {
    ResponseEntity<GetClienteResponse> createCliente(@Valid @RequestBody CreateClienteRequest request);

    ResponseEntity<GetClienteResponse> getClienteById(@PathVariable Long id);

    ResponseEntity<List<GetClienteResponse>> getClienti();
}
