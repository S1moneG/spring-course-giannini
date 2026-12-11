package com.tasgroup.spring_course.controller;

import com.tasgroup.spring_course.controller.Interfaces.OrdiniApi;
import com.tasgroup.spring_course.controller.model.CreateOrdineRequest;
import com.tasgroup.spring_course.controller.model.GetOrdineHistoryResponse;
import com.tasgroup.spring_course.controller.model.GetOrdineResponse;
import com.tasgroup.spring_course.controller.model.PatchOrdineRequest;
import com.tasgroup.spring_course.repository.model.OrdineEntity;
import com.tasgroup.spring_course.service.OrdineHistoryService;
import com.tasgroup.spring_course.service.OrdiniService;
import com.tasgroup.spring_course.utils.enumerations.OrdineStato;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Ordini Controller", description = "Controller con endpoint dedicati agli ordini")
public class OrdiniController implements OrdiniApi {

    @Autowired
    private final OrdiniService ordiniService;

    @Autowired
    private final OrdineHistoryService ordineHistoryService;

    @Override
    @PostMapping("/ordini")
    public ResponseEntity<GetOrdineResponse> postOrdine(@Valid @RequestBody CreateOrdineRequest createOrdineRequest) {
        GetOrdineResponse createOrdineResponse = ordiniService.createOrdine(createOrdineRequest);
        return new ResponseEntity<>(createOrdineResponse, HttpStatus.CREATED);
    }

    @Override
    @GetMapping("/admin/ordini/{id}")
    public ResponseEntity<GetOrdineResponse> getOrdine(@PathVariable Long id) {
        GetOrdineResponse ordineResponse = ordiniService.getOrdine(id);
        return new ResponseEntity<>(ordineResponse, HttpStatus.OK);
    }

    @Override
    @GetMapping("/admin/ordini")
    public ResponseEntity<List<GetOrdineResponse>> getOrdini(@RequestParam(required = false) OrdineStato stato) {
        List<GetOrdineResponse> ordiniResponse = ordiniService.getOrdini(stato);
        return new ResponseEntity<>(ordiniResponse, HttpStatus.OK);
    }

    @Override
    @PatchMapping("/admin/ordini/{id}/stato")
    public ResponseEntity<GetOrdineResponse> patchOrdineStato(@PathVariable Long id, @RequestBody PatchOrdineRequest request) {
        GetOrdineResponse ordineResponse = ordiniService.patchOrdineStato(id, request);
        return new ResponseEntity<>(ordineResponse, HttpStatus.OK);
    }

    @Override
    @GetMapping("/admin/ordini/statistiche/stato")
    public ResponseEntity<List<OrdineEntity.OrdineStatoCountProjection>> getSatisticheOrdineByStato(){
        List<OrdineEntity.OrdineStatoCountProjection> ordineStatoCountProjection = ordiniService.getStatisticheOrdineByStato();
        return new ResponseEntity<>(ordineStatoCountProjection, HttpStatus.OK);
    }

    @Override
    @GetMapping("/admin/ordini/clienti/{clienteId}")
    public ResponseEntity<List<GetOrdineResponse>> getOrdiniCliente(@PathVariable Long clienteId){
        List<GetOrdineResponse> ordineStatoCountProjection = ordiniService.getOrdiniCliente(clienteId);
        return new ResponseEntity<>(ordineStatoCountProjection, HttpStatus.OK);
    }

    @Override
    @GetMapping("/admin/ordini/{id}/storico")
    public ResponseEntity<List<GetOrdineHistoryResponse>> getOrdineHistory(Long id) {
        List<GetOrdineHistoryResponse> getOrdineHistoryResponses = ordineHistoryService.getOrdineHistory(id);
        return new ResponseEntity<>(getOrdineHistoryResponses, HttpStatus.OK);
    }

    @Override
    @GetMapping("/user/ordini")
    public ResponseEntity<List<GetOrdineResponse>> getUserOrdini(Authentication authentication) {
        List<GetOrdineResponse> ordiniResponse = ordiniService.getUserOrdini(authentication.getName());
        return new ResponseEntity<>(ordiniResponse, HttpStatus.OK);
    }
}
