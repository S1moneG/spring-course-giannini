package com.tasgroup.spring_course;

import com.tasgroup.spring_course.controller.model.CreateOrdineRequest;
import com.tasgroup.spring_course.controller.model.GetOrdineResponse;
import com.tasgroup.spring_course.controller.model.PatchOrdineRequest;
import com.tasgroup.spring_course.exception.MyAppException;
import com.tasgroup.spring_course.repository.ClienteRepository;
import com.tasgroup.spring_course.repository.OrdiniRepository;
import com.tasgroup.spring_course.repository.ProdottoRepository;
import com.tasgroup.spring_course.repository.model.*;
import com.tasgroup.spring_course.service.OrdineHistoryService;
import com.tasgroup.spring_course.service.OrdiniService;
import com.tasgroup.spring_course.service.mapper.OrdineMapper;
import com.tasgroup.spring_course.utils.enumerations.OrdineStato;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class Esercitazione02Test {
    @InjectMocks
    private OrdiniService ordiniService;

    @Mock
    private OrdiniRepository ordiniRepository;

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private ProdottoRepository prodottoRepository;

    @Mock
    private OrdineHistoryService ordineHistoryService;

    @Mock
    private OrdineMapper ordineMapper;

    //Test positivo per creazione ordine e calcolo totale
    @Test
    public void testCreateOrdine() {
        //Request
        CreateOrdineRequest createOrdineRequest = new CreateOrdineRequest();
        createOrdineRequest.setClienteId(4L);

        CreateOrdineRequest.Prodotto prodottoRequest = new CreateOrdineRequest.Prodotto();
        prodottoRequest.setProdottoId(1L);
        prodottoRequest.setQuantita(2);

        List<CreateOrdineRequest.Prodotto> prodottiRequestList = new ArrayList<>();
        prodottiRequestList.add(prodottoRequest);

        createOrdineRequest.setProdotti(prodottiRequestList);

        //ClienteEntity
        ClienteEntity clienteEntity = new ClienteEntity();
        clienteEntity.setId(4L);
        clienteEntity.setNome("Mario");
        clienteEntity.setCognome("Rossi");

        //ProdottoEntity
        ProdottoEntity prodottoEntity = new ProdottoEntity();
        prodottoEntity.setId(1L);
        prodottoEntity.setNome("Notebook");
        prodottoEntity.setPrezzo(1.99);
        prodottoEntity.setDisponibile(true);

        //RigheOrdineEntity
        RigaOrdine rigaOrdine = new RigaOrdine();
        rigaOrdine.setId(1L);
        rigaOrdine.setProdotto(prodottoEntity);
        rigaOrdine.setTotaleRiga(3.98);
        rigaOrdine.setPrezzoUnitario(1.99);
        rigaOrdine.setQuantita(2);

        List<RigaOrdine> righeOrdineEntityList = new ArrayList<>();
        righeOrdineEntityList.add(rigaOrdine);

        //OrdineEntityReturned
        OrdineEntity ordineEntity = new OrdineEntity();
        ordineEntity.setId(1L);
        ordineEntity.setCodiceOrdine("codiceTest");
        ordineEntity.setStato(OrdineStato.RICEVUTO);
        ordineEntity.setDataOrdine(LocalDateTime.now());
        ordineEntity.setTotale(3.98);
        ordineEntity.setCliente(clienteEntity);
        ordineEntity.setRigheOrdine(righeOrdineEntityList);

        //Response
        GetOrdineResponse ordineResponse = new GetOrdineResponse();
        ordineResponse.setId(1L);
        ordineResponse.setCodiceOrdine("codiceTest");
        ordineResponse.setDataOrdine(LocalDateTime.now());
        ordineResponse.setStato(OrdineStato.RICEVUTO);
        ordineResponse.setTotale(3.98);

        GetOrdineResponse.Cliente clienteResponse = new GetOrdineResponse.Cliente();
        clienteResponse.setId(4L);
        clienteResponse.setNome("Mario");
        clienteResponse.setCognome("Rossi");

        ordineResponse.setCliente(clienteResponse);

        GetOrdineResponse.RigaOrdine rigaOrdineResponse1 = new GetOrdineResponse.RigaOrdine();
        rigaOrdineResponse1.setProdottoId(1L);
        rigaOrdineResponse1.setQuantita(2);
        rigaOrdineResponse1.setTotaleRiga(3.98);
        rigaOrdineResponse1.setPrezzoUnitario(1.99);
        rigaOrdineResponse1.setNome("NoteBook");

        List<GetOrdineResponse.RigaOrdine> righeOrdineResponseList = new ArrayList<>();
        righeOrdineResponseList.add(rigaOrdineResponse1);

        ordineResponse.setProdotti(righeOrdineResponseList);

        //sostituzioni
        when(clienteRepository.findById(any(Long.class))).thenReturn(Optional.of(clienteEntity));
        when(prodottoRepository.findById(any(Long.class))).thenReturn(Optional.of(prodottoEntity));
        when(ordiniRepository.findByCodiceOrdine(any(String.class))).thenReturn(Optional.of(ordineEntity));
        when(ordiniRepository.save(any(OrdineEntity.class))).thenAnswer((invocation -> {
            OrdineEntity ordineEntityPrezzoTot = invocation.getArgument(0);
            assertEquals(3.98, ordineEntityPrezzoTot.getTotale());
            return ordineEntityPrezzoTot;
        }));
        when(ordineMapper.createOrdineResponseMapper(any(OrdineEntity.class))).thenReturn(ordineResponse);

        GetOrdineResponse getOrdineResponse = ordiniService.createOrdine(createOrdineRequest);

        assertNotNull(getOrdineResponse);
        assertEquals(4L, getOrdineResponse.getCliente().getId());
    }

    @Test
    public void testClienteNotFound() {
        //Request
        CreateOrdineRequest createOrdineRequest = new CreateOrdineRequest();
        createOrdineRequest.setClienteId(4L);

        CreateOrdineRequest.Prodotto prodottoRequest = new CreateOrdineRequest.Prodotto();
        prodottoRequest.setProdottoId(1L);
        prodottoRequest.setQuantita(2);

        List<CreateOrdineRequest.Prodotto> prodottiRequestList = new ArrayList<>();
        prodottiRequestList.add(prodottoRequest);

        createOrdineRequest.setProdotti(prodottiRequestList);

        //sostituzioni
        when(clienteRepository.findById(any(Long.class))).thenReturn(Optional.empty());

        MyAppException ex = assertThrows(
                MyAppException.class, () -> {
                    ordiniService.createOrdine(createOrdineRequest);
                }
        );

        assertEquals("Cliente con id: " + createOrdineRequest.getClienteId() + " non esiste", ex.getMessage());
        assertEquals(HttpStatus.NOT_FOUND, ex.getCode());
    }

    @Test
    public void testProdottoNotFound() {
        //Request
        CreateOrdineRequest createOrdineRequest = new CreateOrdineRequest();
        createOrdineRequest.setClienteId(4L);

        CreateOrdineRequest.Prodotto prodottoRequest = new CreateOrdineRequest.Prodotto();
        prodottoRequest.setProdottoId(1L);
        prodottoRequest.setQuantita(2);

        List<CreateOrdineRequest.Prodotto> prodottiRequestList = new ArrayList<>();
        prodottiRequestList.add(prodottoRequest);

        createOrdineRequest.setProdotti(prodottiRequestList);

        //ClienteEntity
        ClienteEntity clienteEntity = new ClienteEntity();
        clienteEntity.setId(4L);
        clienteEntity.setNome("Mario");
        clienteEntity.setCognome("Rossi");

        //sostituzioni
        when(clienteRepository.findById(any(Long.class))).thenReturn(Optional.of(clienteEntity));
        when(prodottoRepository.findById(any(Long.class))).thenReturn(Optional.empty());

        MyAppException ex = assertThrows(
                MyAppException.class, () -> {
                    ordiniService.createOrdine(createOrdineRequest);
                }
        );

        assertEquals("Prodotto con id: " + createOrdineRequest.getProdotti().getFirst().getProdottoId() + " non esiste", ex.getMessage());
        assertEquals(HttpStatus.NOT_FOUND, ex.getCode());
    }

    @Test
    public void testGetOrdine() {
        Long id = 4L;

        //ClienteEntity
        ClienteEntity clienteEntity = new ClienteEntity();
        clienteEntity.setId(4L);
        clienteEntity.setNome("Mario");
        clienteEntity.setCognome("Rossi");

        //ProdottoEntity
        List<RigaOrdine> righeOrdineEntityList = getRigheOrdine();

        //OrdineEntityReturned
        OrdineEntity ordineEntity = new OrdineEntity();
        ordineEntity.setId(1L);
        ordineEntity.setCodiceOrdine("codiceTest");
        ordineEntity.setStato(OrdineStato.RICEVUTO);
        ordineEntity.setDataOrdine(LocalDateTime.now());
        ordineEntity.setTotale(3.98);
        ordineEntity.setCliente(clienteEntity);
        ordineEntity.setRigheOrdine(righeOrdineEntityList);

        //Response
        GetOrdineResponse ordineResponse = new GetOrdineResponse();
        ordineResponse.setId(1L);
        ordineResponse.setCodiceOrdine("codiceTest");
        ordineResponse.setDataOrdine(LocalDateTime.now());
        ordineResponse.setStato(OrdineStato.RICEVUTO);
        ordineResponse.setTotale(3.98);

        GetOrdineResponse.Cliente clienteResponse = new GetOrdineResponse.Cliente();
        clienteResponse.setId(4L);
        clienteResponse.setNome("Mario");
        clienteResponse.setCognome("Rossi");

        ordineResponse.setCliente(clienteResponse);

        GetOrdineResponse.RigaOrdine rigaOrdineResponse1 = new GetOrdineResponse.RigaOrdine();
        rigaOrdineResponse1.setProdottoId(1L);
        rigaOrdineResponse1.setQuantita(2);
        rigaOrdineResponse1.setTotaleRiga(3.98);
        rigaOrdineResponse1.setPrezzoUnitario(1.99);
        rigaOrdineResponse1.setNome("NoteBook");

        List<GetOrdineResponse.RigaOrdine> righeOrdineResponseList = new ArrayList<>();
        righeOrdineResponseList.add(rigaOrdineResponse1);

        ordineResponse.setProdotti(righeOrdineResponseList);

        when(ordiniRepository.findById(any(Long.class))).thenReturn(Optional.of(ordineEntity));
        when(ordineMapper.createOrdineResponseMapper(any(OrdineEntity.class))).thenReturn(ordineResponse);

        GetOrdineResponse getOrdineResponse = ordiniService.getOrdine(id);

        assertNotNull(getOrdineResponse);
        assertEquals(1L, getOrdineResponse.getId());
    }

    @Test
    public void testGetOrdineNotFound() {
        Long id = 4L;

        when(ordiniRepository.findById(any(Long.class))).thenReturn(Optional.empty());

        MyAppException ex = assertThrows(
                MyAppException.class, () -> {
                    ordiniService.getOrdine(id);
                }
        );

        assertEquals("Ordine con id: " + id + " non esiste", ex.getMessage());
        assertEquals(HttpStatus.NOT_FOUND, ex.getCode());
    }

    @Test
    public void testPatchOrdineStato() {
        Long id = 6L;
        PatchOrdineRequest patchOrdineRequest = new PatchOrdineRequest();
        patchOrdineRequest.setStato("ANNULLATO");

        //ClienteEntity
        ClienteEntity clienteEntity = new ClienteEntity();
        clienteEntity.setId(4L);
        clienteEntity.setNome("Mario");
        clienteEntity.setCognome("Rossi");

        //ProdottoEntity
        List<RigaOrdine> righeOrdineEntityList = getRigheOrdine();

        //OrdineEntityReturned
        OrdineEntity ordineEntity = new OrdineEntity();
        ordineEntity.setId(1L);
        ordineEntity.setCodiceOrdine("codiceTest");
        ordineEntity.setStato(OrdineStato.RICEVUTO);
        ordineEntity.setDataOrdine(LocalDateTime.now());
        ordineEntity.setTotale(3.98);
        ordineEntity.setCliente(clienteEntity);
        ordineEntity.setRigheOrdine(righeOrdineEntityList);

        //Response
        GetOrdineResponse ordineResponse = new GetOrdineResponse();
        ordineResponse.setId(1L);
        ordineResponse.setCodiceOrdine("codiceTest");
        ordineResponse.setDataOrdine(LocalDateTime.now());
        ordineResponse.setStato(OrdineStato.ANNULLATO);
        ordineResponse.setTotale(3.98);

        GetOrdineResponse.Cliente clienteResponse = new GetOrdineResponse.Cliente();
        clienteResponse.setId(4L);
        clienteResponse.setNome("Mario");
        clienteResponse.setCognome("Rossi");

        ordineResponse.setCliente(clienteResponse);

        GetOrdineResponse.RigaOrdine rigaOrdineResponse1 = new GetOrdineResponse.RigaOrdine();
        rigaOrdineResponse1.setProdottoId(1L);
        rigaOrdineResponse1.setQuantita(2);
        rigaOrdineResponse1.setTotaleRiga(3.98);
        rigaOrdineResponse1.setPrezzoUnitario(1.99);
        rigaOrdineResponse1.setNome("NoteBook");

        List<GetOrdineResponse.RigaOrdine> righeOrdineResponseList = new ArrayList<>();
        righeOrdineResponseList.add(rigaOrdineResponse1);

        ordineResponse.setProdotti(righeOrdineResponseList);

        when(ordiniRepository.findById(any(Long.class))).thenReturn(Optional.of(ordineEntity));
        when(ordineMapper.createOrdineResponseMapper(any(OrdineEntity.class))).thenReturn(ordineResponse);

        GetOrdineResponse getOrdineResponse = ordiniService.patchOrdineStato(id, patchOrdineRequest);

        assertNotNull(getOrdineResponse);
        assertEquals(OrdineStato.ANNULLATO, getOrdineResponse.getStato());
    }

    @Test
    public void testPatchOrdineStato409() {
        Long id = 6L;
        PatchOrdineRequest patchOrdineRequest = new PatchOrdineRequest();
        patchOrdineRequest.setStato("ANNULLATO");

        //ClienteEntity
        ClienteEntity clienteEntity = new ClienteEntity();
        clienteEntity.setId(4L);
        clienteEntity.setNome("Mario");
        clienteEntity.setCognome("Rossi");

        //ProdottoEntity
        List<RigaOrdine> righeOrdineEntityList = getRigheOrdine();

        //OrdineEntityReturned
        OrdineEntity ordineEntity = new OrdineEntity();
        ordineEntity.setId(1L);
        ordineEntity.setCodiceOrdine("codiceTest");
        ordineEntity.setStato(OrdineStato.SPEDITO);
        ordineEntity.setDataOrdine(LocalDateTime.now());
        ordineEntity.setTotale(3.98);
        ordineEntity.setCliente(clienteEntity);
        ordineEntity.setRigheOrdine(righeOrdineEntityList);

        when(ordiniRepository.findById(any(Long.class))).thenReturn(Optional.of(ordineEntity));

        MyAppException ex = assertThrows(
                MyAppException.class, () -> {
                    ordiniService.patchOrdineStato(id, patchOrdineRequest);
                }
        );

        assertEquals("Transizione non consentita", ex.getMessage());
        assertEquals(HttpStatus.CONFLICT, ex.getCode());
    }

    @Test
    public void testGetOrdiniCliente() {
        Long id = 4L;

        //ClienteEntity
        ClienteEntity clienteEntity = new ClienteEntity();
        clienteEntity.setId(id);
        clienteEntity.setNome("Mario");
        clienteEntity.setCognome("Rossi");

        //ProdottoEntity
        List<RigaOrdine> righeOrdineEntityList = getRigheOrdine();

        //OrdineEntityReturned
        OrdineEntity ordineEntity = new OrdineEntity();
        ordineEntity.setId(1L);
        ordineEntity.setCodiceOrdine("codiceTest");
        ordineEntity.setStato(OrdineStato.RICEVUTO);
        ordineEntity.setDataOrdine(LocalDateTime.now());
        ordineEntity.setTotale(3.98);
        ordineEntity.setCliente(clienteEntity);
        ordineEntity.setRigheOrdine(righeOrdineEntityList);

        List<OrdineEntity> ordineEntityList = new ArrayList<>();
        ordineEntityList.add(ordineEntity);

        //Response
        GetOrdineResponse ordineResponse = new GetOrdineResponse();
        ordineResponse.setId(1L);
        ordineResponse.setCodiceOrdine("codiceTest");
        ordineResponse.setDataOrdine(LocalDateTime.now());
        ordineResponse.setStato(OrdineStato.ANNULLATO);
        ordineResponse.setTotale(3.98);

        GetOrdineResponse.Cliente clienteResponse = new GetOrdineResponse.Cliente();
        clienteResponse.setId(4L);
        clienteResponse.setNome("Mario");
        clienteResponse.setCognome("Rossi");

        ordineResponse.setCliente(clienteResponse);

        GetOrdineResponse.RigaOrdine rigaOrdineResponse1 = new GetOrdineResponse.RigaOrdine();
        rigaOrdineResponse1.setProdottoId(1L);
        rigaOrdineResponse1.setQuantita(2);
        rigaOrdineResponse1.setTotaleRiga(3.98);
        rigaOrdineResponse1.setPrezzoUnitario(1.99);
        rigaOrdineResponse1.setNome("NoteBook");

        List<GetOrdineResponse.RigaOrdine> righeOrdineResponseList = new ArrayList<>();
        righeOrdineResponseList.add(rigaOrdineResponse1);

        ordineResponse.setProdotti(righeOrdineResponseList);

        when(ordiniRepository.findByClienteId(any(Long.class))).thenReturn(ordineEntityList);
        when(ordineMapper.createOrdineResponseMapper(any(OrdineEntity.class))).thenReturn(ordineResponse);

        List<GetOrdineResponse> getOrdineResponseList = ordiniService.getOrdiniCliente(id);

        assertNotNull(getOrdineResponseList);
        for (GetOrdineResponse getOrdineResponse : getOrdineResponseList) {
            assertEquals(id, getOrdineResponse.getCliente().getId());
        }

    }

    private static @NonNull List<RigaOrdine> getRigheOrdine() {
        //Prodotto
        ProdottoEntity prodottoEntity = new ProdottoEntity();
        prodottoEntity.setId(1L);
        prodottoEntity.setNome("Notebook");
        prodottoEntity.setPrezzo(1.99);
        prodottoEntity.setDisponibile(true);

        //RigheOrdineEntity
        RigaOrdine rigaOrdine = new RigaOrdine();
        rigaOrdine.setId(1L);
        rigaOrdine.setProdotto(prodottoEntity);
        rigaOrdine.setTotaleRiga(3.98);
        rigaOrdine.setPrezzoUnitario(1.99);
        rigaOrdine.setQuantita(2);

        List<RigaOrdine> righeOrdineEntityList = new ArrayList<>();
        righeOrdineEntityList.add(rigaOrdine);
        return righeOrdineEntityList;
    }

}
