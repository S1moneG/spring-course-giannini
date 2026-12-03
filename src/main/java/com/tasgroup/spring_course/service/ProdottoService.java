package com.tasgroup.spring_course.service;

import com.tasgroup.spring_course.controller.model.CreateProdottoRequest;
import com.tasgroup.spring_course.controller.model.GetProdottoResponse;
import com.tasgroup.spring_course.exception.MyAppException;
import com.tasgroup.spring_course.repository.ProdottoRepository;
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
    public void createProdotto(CreateProdottoRequest request) {
        ProdottoEntity clienteEntity = prodottoMapper.createRequestToEntity(request);
        prodottoRepository.save(clienteEntity);

        if(prodottoRepository.findByCodice(clienteEntity.getCodice()).isEmpty()) {
            log.error("Errore nel recuperare il prodotto creato tramite la seguente request: {}", request);
            throw new MyAppException(
                    "Errore nel salvataggio del prodotto nel db", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Transactional(readOnly = true)
    public GetProdottoResponse getProdottoById(Long id) {
        ProdottoEntity clienteEntity = prodottoRepository.findById(id).orElseThrow(
                ()-> new MyAppException(
                        "Prodotto con id: " + id + " non è esiste",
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
