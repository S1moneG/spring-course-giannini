package com.tasgroup.spring_course.service;

import com.tasgroup.spring_course.controller.model.CreateProdottoRequest;
import com.tasgroup.spring_course.controller.model.GetProdottoResponse;
import com.tasgroup.spring_course.exception.MyAppException;
import com.tasgroup.spring_course.repository.ProdottoRepository;
import com.tasgroup.spring_course.repository.model.ClienteEntity;
import com.tasgroup.spring_course.repository.model.ProdottoEntity;
import com.tasgroup.spring_course.service.mapper.ProdottoMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class ProdottoService {

    private final ProdottoRepository prodottoRepository;
    private final ProdottoMapper prodottoMapper;

    @Transactional
    public GetProdottoResponse createProdotto(CreateProdottoRequest request) {
        ProdottoEntity prodottoEntity = prodottoMapper.createRequestToEntity(request);

        if(prodottoRepository.findByCodice(prodottoEntity.getCodice()).isPresent()) {
            throw new MyAppException("Prodotto con codice: " + prodottoEntity.getCodice() + " esiste già", HttpStatus.CONFLICT);
        }

        prodottoRepository.save(prodottoEntity);

        ProdottoEntity savedProdottoEntity = prodottoRepository.findByCodice(prodottoEntity.getCodice()).
                orElseThrow(()-> new MyAppException(
                        "Il prodotto con codice: " + prodottoEntity.getCodice() + " non è stato salvato correttamente",
                        HttpStatus.NOT_FOUND)
                );

        return prodottoMapper.entityToResponse(savedProdottoEntity);
    }

    @Transactional(readOnly = true)
    public GetProdottoResponse getProdottoById(Long id) {
        ProdottoEntity clienteEntity = prodottoRepository.findById(id).orElseThrow(
                ()-> new MyAppException(
                        "Prodotto con id: " + id + " non esiste",
                        HttpStatus.NOT_FOUND)
        );

        return prodottoMapper.entityToResponse(clienteEntity);
    }

    @Transactional(readOnly = true)
    public List<GetProdottoResponse> getProdotti() {
        List<ProdottoEntity> clienteEntityList = prodottoRepository.findAll();
        List<GetProdottoResponse> clienteResponseList = new ArrayList<>();
        for (ProdottoEntity clienteEntity : clienteEntityList) {
            GetProdottoResponse clienteResponse = prodottoMapper.entityToResponse(clienteEntity);
            clienteResponseList.add(clienteResponse);
        }
        return clienteResponseList;
    }
}
