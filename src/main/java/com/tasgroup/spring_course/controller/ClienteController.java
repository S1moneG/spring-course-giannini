package com.tasgroup.spring_course.controller;

import com.tasgroup.spring_course.controller.Interfaces.ClienteApi;
import com.tasgroup.spring_course.controller.model.CreateClienteRequest;
import com.tasgroup.spring_course.controller.model.GetClienteResponse;
import com.tasgroup.spring_course.service.ClienteService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clienti")
@RequiredArgsConstructor
@Tag(name = "Clienti Endpoints", description = "Endpoints dedicati alla gestione dei clienti")
public class ClienteController implements ClienteApi {

    private final ClienteService clienteService;

    @PostMapping
    @Override
    public ResponseEntity<GetClienteResponse> createCliente(@Valid @RequestBody CreateClienteRequest request) {
        GetClienteResponse clienteResponse = clienteService.createCliente(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteResponse);
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<GetClienteResponse> getClienteById(Long id) {
        GetClienteResponse clienteResponse = clienteService.getClienteById(id);
        return ResponseEntity.status(HttpStatus.OK).body(clienteResponse);
    }

    @GetMapping
    @Override
    public ResponseEntity<List<GetClienteResponse>> getClienti() {
        List<GetClienteResponse> clienteResponseList = clienteService.getClienti();
        return ResponseEntity.status(HttpStatus.OK).body(clienteResponseList);
    }
}