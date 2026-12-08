package com.tasgroup.spring_course.service;

import com.tasgroup.spring_course.controller.model.CreateClienteRequest;
import com.tasgroup.spring_course.controller.model.GetClienteResponse;
import com.tasgroup.spring_course.exception.MyAppException;
import com.tasgroup.spring_course.repository.ClienteRepository;
import com.tasgroup.spring_course.repository.model.ClienteEntity;
import com.tasgroup.spring_course.repository.model.OrdineEntity;
import com.tasgroup.spring_course.service.mapper.ClienteMapper;
import com.tasgroup.spring_course.utils.enumerations.OperazioniOrdine;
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
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;
    private final AddressClientService addressClientService;

    @Transactional
    public GetClienteResponse createCliente(CreateClienteRequest request) {
        addressClientService.checkCap(request.getCap());

        ClienteEntity clienteEntity = clienteMapper.createRequestToEntity(request);
        if (clienteRepository.findByEmail(clienteEntity.getEmail()).isPresent()) {
            throw new MyAppException("Email: " + clienteEntity.getEmail() + " non disponibile", HttpStatus.CONFLICT);
        }

        clienteRepository.save(clienteEntity);

        ClienteEntity savedClienteEntity = clienteRepository.findByEmail(clienteEntity.getEmail()).
                orElseThrow(()-> new MyAppException(
                        "Il cliente: " + clienteEntity.getEmail() + " non è stato salvato correttamente",
                        HttpStatus.NOT_FOUND)
                );

        return clienteMapper.entityToResponse(savedClienteEntity);
    }

    @Transactional(readOnly = true)
    public GetClienteResponse getClienteById(Long id) {
        ClienteEntity clienteEntity = clienteRepository.findById(id).orElseThrow(
                ()-> new MyAppException(
                        "Cliente con id: " + id + " non è esiste",
                        HttpStatus.NOT_FOUND)
        );

        return clienteMapper.entityToResponse(clienteEntity);
    }

    @Transactional(readOnly = true)
    public List<GetClienteResponse> getClienti() {
        List<ClienteEntity> clienteEntityList = clienteRepository.findAll();
        List<GetClienteResponse> clienteResponseList = new ArrayList<>();
        for (ClienteEntity clienteEntity : clienteEntityList) {
            GetClienteResponse clienteResponse = clienteMapper.entityToResponse(clienteEntity);
            clienteResponseList.add(clienteResponse);
        }
        return clienteResponseList;
    }
}
