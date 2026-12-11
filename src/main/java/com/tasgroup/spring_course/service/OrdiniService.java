package com.tasgroup.spring_course.service;

import com.tasgroup.spring_course.controller.model.CreateOrdineRequest;
import com.tasgroup.spring_course.controller.model.GetOrdineResponse;
import com.tasgroup.spring_course.controller.model.PatchOrdineRequest;
import com.tasgroup.spring_course.exception.MyAppException;
import com.tasgroup.spring_course.repository.ClienteRepository;
import com.tasgroup.spring_course.repository.OrdiniRepository;
import com.tasgroup.spring_course.repository.ProdottoRepository;
import com.tasgroup.spring_course.repository.model.ClienteEntity;
import com.tasgroup.spring_course.repository.model.OrdineEntity;
import com.tasgroup.spring_course.repository.model.ProdottoEntity;
import com.tasgroup.spring_course.repository.model.RigaOrdine;
import com.tasgroup.spring_course.service.mapper.OrdineMapper;
import com.tasgroup.spring_course.utils.enumerations.OperazioniOrdine;
import com.tasgroup.spring_course.utils.enumerations.OrdineStato;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrdiniService {

    private final OrdineMapper ordineMapper;
    private final OrdiniRepository ordiniRepository;
    private final ClienteRepository clienteRepository;
    private final ProdottoRepository prodottoRepository;
    private final OrdineHistoryService ordineHistoryService;

    @Transactional
    public GetOrdineResponse createOrdine(CreateOrdineRequest createOrdineRequest) {
        OrdineEntity ordineEntity = new OrdineEntity();

        ClienteEntity clienteEntity = createBusinessCheckCliente(createOrdineRequest.getClienteId());
        List<ProdottoEntity> prodottoEntityList = createBusinessCheckProdotto(createOrdineRequest.getProdotti());

        completeOrdineEntity(ordineEntity, clienteEntity, prodottoEntityList, createOrdineRequest.getProdotti());

        ordiniRepository.save(ordineEntity);

        OrdineEntity savedOrdineEntity = ordiniRepository.findByCodiceOrdine(ordineEntity.getCodiceOrdine()).
                orElseThrow(()-> new MyAppException(
                        "L'ordine: " + ordineEntity.getCodiceOrdine() + " non è stato salvato correttamente",
                        HttpStatus.NOT_FOUND)
                );

        ordineHistoryService.createOrdineHistory(savedOrdineEntity, OperazioniOrdine.CREAZIONE, null);

        return ordineMapper.createOrdineResponseMapper(savedOrdineEntity);
    }

    private ClienteEntity createBusinessCheckCliente(Long clienteId) {
        ClienteEntity clienteEntity = clienteRepository.findById(clienteId).orElseThrow(
                () -> new MyAppException("Cliente con id: " + clienteId + " non esiste", HttpStatus.NOT_FOUND));

        return clienteEntity;
    }

    private List<ProdottoEntity> createBusinessCheckProdotto(List<CreateOrdineRequest.Prodotto> prodotti) {

        if(prodotti.isEmpty()) {
            throw new MyAppException("Inserire almeno un prodotto", HttpStatus.BAD_REQUEST);
        }

        List<ProdottoEntity> prodottoEntityList = new ArrayList<>();

        for(CreateOrdineRequest.Prodotto prodotto : prodotti){
            if(prodotto.getQuantita() < 1 || prodotto.getQuantita() > 999) {
                throw new MyAppException(
                        "Prodotto con id: " + prodotto.getProdottoId() + " deve avere una quantita compresa tra 1 e 999",
                        HttpStatus.BAD_REQUEST
                );
            }

            ProdottoEntity prodottoEntity = prodottoRepository.findById(prodotto.getProdottoId()).orElseThrow(
                    () -> new MyAppException("Prodotto con id: " + prodotto.getProdottoId() + " non esiste", HttpStatus.NOT_FOUND));

            if(!prodottoEntity.getDisponibile()) {
                throw new MyAppException("Prodotto con id: " + prodotto.getProdottoId() + " non disponibile al momento", HttpStatus.CONFLICT);
            }

            if(prodottoEntity.getPrezzo() <= 0) {
                throw new MyAppException("Prodotto con id: " + prodotto.getProdottoId() + " ha un prezzo non previsto", HttpStatus.CONFLICT);
            }

            prodottoEntityList.add(prodottoEntity);
        }

        return prodottoEntityList;
    }

    private void completeOrdineEntity(OrdineEntity ordineEntity, ClienteEntity clienteEntity, List<ProdottoEntity> prodottoEntityList, List<CreateOrdineRequest.Prodotto> prodotti) {
        String codiceOrdine = UUID.randomUUID().toString().replace("-", "").substring(0,30);

        double totale = 0;

        for(CreateOrdineRequest.Prodotto prodottoRequest : prodotti) {

            RigaOrdine rigaOrdine = new RigaOrdine();

            double totaleRiga = 0;

            ProdottoEntity prodottoEntity = prodottoEntityList.stream()
                    .filter(prodottoEntity2 ->
                            prodottoEntity2.getId().equals(prodottoRequest.getProdottoId())).findFirst().orElseThrow(
                                    () -> new MyAppException("Prodotto con id: " + prodottoRequest.getProdottoId() + " non esiste",
                                            HttpStatus.NOT_FOUND));

            totaleRiga = prodottoRequest.getQuantita() * prodottoEntity.getPrezzo();
            totaleRiga = Math.round(totaleRiga * 100.0) / 100.0;

            totale += totaleRiga;

            rigaOrdine.setProdotto(prodottoEntity);
            rigaOrdine.setTotaleRiga(totaleRiga);
            rigaOrdine.setQuantita(prodottoRequest.getQuantita());
            rigaOrdine.setPrezzoUnitario(prodottoEntity.getPrezzo());

            ordineEntity.addRigaOrdine(rigaOrdine);
        }

        ordineEntity.setStato(OrdineStato.RICEVUTO);
        ordineEntity.setCodiceOrdine(codiceOrdine);
        ordineEntity.setDataOrdine(LocalDateTime.now());
        ordineEntity.setCliente(clienteEntity);
        ordineEntity.setTotale(totale);
    }



    public GetOrdineResponse getOrdine(Long id) {
        OrdineEntity ordineEntity = ordiniRepository.findById(id).orElseThrow(()->
                new MyAppException("Ordine con id: " + id + " non esiste", HttpStatus.NOT_FOUND));

        return ordineMapper.createOrdineResponseMapper(ordineEntity);
    }



    public List<GetOrdineResponse> getOrdini(OrdineStato stato) {

        List<OrdineEntity> ordiniEntities;

        if(stato == null) {
            ordiniEntities = ordiniRepository.findAll();
        } else {
            ordiniEntities = ordiniRepository.findByStato(stato);
        }

        List<GetOrdineResponse> ordiniResponse = new ArrayList<>();

        if(!ordiniEntities.isEmpty()) {
            for(OrdineEntity ordineEntity : ordiniEntities) {
                GetOrdineResponse singleOrdineResponse = ordineMapper.createOrdineResponseMapper(ordineEntity);
                ordiniResponse.add(singleOrdineResponse);
            }
        }

        return ordiniResponse;
    }



    public GetOrdineResponse patchOrdineStato(Long id, PatchOrdineRequest request) {
        OrdineStato newStato = null;
        try {
            if (!OrdineStato.valueOf(request.getStato()).equals(OrdineStato.RICEVUTO)){
                newStato = OrdineStato.valueOf(request.getStato());
            } else {
                throw new MyAppException("Il valore: '" + request.getStato() + "' non è tra quelli previsti", HttpStatus.BAD_REQUEST);
            }
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new MyAppException("Il valore: '" + request.getStato() + "' non è tra quelli previsti", HttpStatus.BAD_REQUEST);
        }

        OrdineEntity ordineEntity = ordiniRepository.findById(id).orElseThrow(()-> new MyAppException("Ordine con id: " + id + " non esiste", HttpStatus.NOT_FOUND));

        switch (ordineEntity.getStato()){
            case RICEVUTO -> {
                if(newStato.equals(OrdineStato.IN_LAVORAZIONE) || newStato.equals(OrdineStato.ANNULLATO)) {
                    return executeUpdateOrdineStato(ordineEntity, newStato, id);
                } else {
                    throw new MyAppException("Transizione non consentita", HttpStatus.CONFLICT);
                }
            }
            case IN_LAVORAZIONE -> {
                if(newStato.equals(OrdineStato.SPEDITO) || newStato.equals(OrdineStato.ANNULLATO)) {
                    return executeUpdateOrdineStato(ordineEntity, newStato, id);
                } else {
                    throw new MyAppException("Transizione non consentita", HttpStatus.CONFLICT);
                }
            }
            case SPEDITO, ANNULLATO -> throw new MyAppException("Transizione non consentita", HttpStatus.CONFLICT);

            case null, default -> throw new MyAppException("Dati sporchi nel db", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public GetOrdineResponse executeUpdateOrdineStato(
            OrdineEntity ordineEntity,
            OrdineStato newStato,
            Long id
    ) {

        OrdineStato oldStato = ordineEntity.getStato();
        ordineEntity.setStato(newStato);

        ordiniRepository.save(ordineEntity);
        OrdineEntity updatedEntity = ordiniRepository.findById(id).orElseThrow(() ->
                new MyAppException(
                        "Ordine con id: " + id + " non trovato in seguito al update",
                        HttpStatus.NOT_FOUND
                ));

        ordineHistoryService.createOrdineHistory(
                updatedEntity,
                newStato.equals(OrdineStato.ANNULLATO) ? OperazioniOrdine.ANNULLAMENTO : OperazioniOrdine.CAMBIO_STATO,
                oldStato
        );

        return ordineMapper.createOrdineResponseMapper(updatedEntity);
    }

    public List<OrdineEntity.OrdineStatoCountProjection> getStatisticheOrdineByStato() {
        return ordiniRepository.countOrdiniByStato();
    }

    public List<GetOrdineResponse> getOrdiniCliente(Long clienteId) {
        List<OrdineEntity> ordineEntityList = ordiniRepository.findByClienteId(clienteId);

        List<GetOrdineResponse> ordineResponses = new ArrayList<>();
        if (!ordineEntityList.isEmpty()) {
            for(OrdineEntity ordineEntity : ordineEntityList) {
                GetOrdineResponse singleOrdineResponse = ordineMapper.createOrdineResponseMapper(ordineEntity);
                ordineResponses.add(singleOrdineResponse);
            }
        }
        return ordineResponses;
    }

    public List<GetOrdineResponse> getUserOrdini(String name) {
        List<OrdineEntity> ordiniEntities;

        ClienteEntity clienteEntity = clienteRepository.findByEmail(name).orElseThrow(
                () -> new MyAppException(
                        "Lo user attuale: " + name + " non ha un cliente associato. Creare un cliente con email = " + name,
                        HttpStatus.NOT_FOUND)
        );

        ordiniEntities = ordiniRepository.findByClienteId(clienteEntity.getId());

        List<GetOrdineResponse> ordiniResponse = new ArrayList<>();

        if(!ordiniEntities.isEmpty()) {
            for(OrdineEntity ordineEntity : ordiniEntities) {
                GetOrdineResponse singleOrdineResponse = ordineMapper.createOrdineResponseMapper(ordineEntity);
                ordiniResponse.add(singleOrdineResponse);
            }
        }

        return ordiniResponse;
    }
}
