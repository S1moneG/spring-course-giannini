package com.tasgroup.spring_course;

import com.tasgroup.spring_course.controller.model.*;
import com.tasgroup.spring_course.repository.ClienteRepository;
import com.tasgroup.spring_course.repository.OrdineHistoryMongoRepository;
import com.tasgroup.spring_course.repository.OrdiniRepository;
import com.tasgroup.spring_course.repository.ProdottoRepository;
import com.tasgroup.spring_course.repository.model.*;
import com.tasgroup.spring_course.utils.enumerations.OperazioniOrdine;
import com.tasgroup.spring_course.utils.enumerations.OrdineStato;
import org.flywaydb.core.Flyway;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class IntegrationTest extends AbstractIntegrationTest {
    @Autowired
    private TestRestTemplate testRestTemplate;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdottoRepository prodottoRepository;

    @Autowired
    private OrdiniRepository ordiniRepository;

     @Autowired
     private OrdineHistoryMongoRepository ordineHistoryMongoRepository;

    /*@BeforeEach
    void setUp(){
        clienteRepository.deleteAll();
        ordiniRepository.deleteAll();
        prodottoRepository.deleteAll();
        ordineHistoryMongoRepository.deleteAll();
    }*/

    @Test
    void testCreazioneCliente() {
        CreateClienteRequest request = new CreateClienteRequest();
        request.setNome("Test");
        request.setCognome("Test");
        request.setEmail("test.test@test.it");
        request.setIndirizzo("Via Test 1");
        request.setCitta("Test City");
        request.setCap("20100");

        ResponseEntity<GetClienteResponse> response = testRestTemplate.postForEntity(
                "/api/clienti",
                request,
                GetClienteResponse.class
        );

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("test.test@test.it", response.getBody().getEmail());

        ClienteEntity clienteEntity = clienteRepository.findByEmail("test.test@test.it").orElseThrow();

        assertNotNull(clienteEntity.getId());
        assertEquals("test.test@test.it", clienteEntity.getEmail());
    }

    @Test
    void testCreazioneProdotto() {
        CreateProdottoRequest request = new CreateProdottoRequest();
        request.setCodice("PROD-001");
        request.setNome("Test");
        request.setDescrizione("descrizione test");
        request.setPrezzo(1.99);
        request.setDisponibile(true);

        ResponseEntity<GetProdottoResponse> response = testRestTemplate.postForEntity(
                "/api/prodotti",
                request,
                GetProdottoResponse.class
        );

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("PROD-001", response.getBody().getCodice());

        ProdottoEntity prodottoEntity = prodottoRepository.findByCodice("PROD-001").orElseThrow();

        assertNotNull(prodottoEntity.getId());
        assertEquals("PROD-001", prodottoEntity.getCodice());
    }

    @Test
    void testCreazioneOrdine() {
        CreateClienteRequest requestCliente = new CreateClienteRequest();
        requestCliente.setNome("Test");
        requestCliente.setCognome("Test");
        requestCliente.setEmail("test.test@test.it");
        requestCliente.setIndirizzo("Via Test 1");
        requestCliente.setCitta("Test City");
        requestCliente.setCap("20100");

        testRestTemplate.postForEntity(
                "/api/clienti",
                requestCliente,
                GetClienteResponse.class
        );

        CreateProdottoRequest requestProdotto = new CreateProdottoRequest();
        requestProdotto.setCodice("PROD-001");
        requestProdotto.setNome("Test");
        requestProdotto.setDescrizione("descrizione test");
        requestProdotto.setPrezzo(1.99);
        requestProdotto.setDisponibile(true);

        testRestTemplate.postForEntity(
                "/api/prodotti",
                requestProdotto,
                GetProdottoResponse.class
        );

        CreateOrdineRequest request = getCreateOrdineRequest();

        double totale = 1.99*3;

        ResponseEntity<GetOrdineResponse> response = testRestTemplate.postForEntity(
                "/api/ordini",
                request,
                GetOrdineResponse.class
        );

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getCodiceOrdine());
        assertNotNull(response.getBody().getDataOrdine());
        assertEquals(1L, response.getBody().getCliente().getId());
        assertEquals(1L, response.getBody().getProdotti().getFirst().getProdottoId());
        assertEquals(OrdineStato.RICEVUTO, response.getBody().getStato());
        assertEquals(totale, response.getBody().getTotale());

        OrdineEntity ordineEntity = ordiniRepository.findByCodiceOrdine(response.getBody().getCodiceOrdine()).orElseThrow();

        assertNotNull(ordineEntity.getId());
        assertEquals(1L, ordineEntity.getCliente().getId());
        assertEquals(1L, ordineEntity.getRigheOrdine().getFirst().getProdotto().getId());
        assertEquals(totale, ordineEntity.getTotale());

        List<OrdineHistory> ordineHistoryList = ordineHistoryMongoRepository.findByOrdineId(ordineEntity.getId()).orElseThrow();
        assertNotNull(ordineHistoryList.getFirst());
        assertNotNull(ordineHistoryList.getFirst().getId());
        assertEquals(ordineEntity.getId(), ordineHistoryList.getFirst().getOrdineId());
        assertEquals(OperazioniOrdine.CREAZIONE, ordineHistoryList.getFirst().getOperazione());
    }

    private static @NonNull CreateOrdineRequest getCreateOrdineRequest() {
        List<CreateOrdineRequest.Prodotto> prodottoListRequest = new ArrayList<>();
        CreateOrdineRequest.Prodotto prodotto1 = new CreateOrdineRequest.Prodotto();
        prodotto1.setProdottoId(1L);
        prodotto1.setQuantita(1);
        CreateOrdineRequest.Prodotto prodotto2 = new CreateOrdineRequest.Prodotto();
        prodotto2.setProdottoId(1L);
        prodotto2.setQuantita(2);
        prodottoListRequest.add(prodotto1);
        prodottoListRequest.add(prodotto2);

        CreateOrdineRequest request = new CreateOrdineRequest();
        request.setClienteId(1L);
        request.setProdotti(prodottoListRequest);
        return request;
    }

}

