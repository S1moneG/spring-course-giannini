package com.tasgroup.spring_course.controller.Interfaces;

import com.tasgroup.spring_course.controller.advice.model.ApiErrorResponse;
import com.tasgroup.spring_course.controller.model.CreateProdottoRequest;
import com.tasgroup.spring_course.controller.model.GetClienteResponse;
import com.tasgroup.spring_course.controller.model.GetProdottoResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface ProdottoApi {

    @Operation(summary = "Post Prodotto", description = "Endpoint usato per la creazione di un prodotto")
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Prodotto creato correttamente",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "codice": "PROD-005",
                                                  "descrizione": "iPad pro",
                                                  "disponibile": false,
                                                  "id": 5,
                                                  "nome": "iPad pro",
                                                  "prezzo": 1250.9
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = GetProdottoResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Il body della request non è valido",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "error": "Bad Request",
                                                  "message": "il campo codice è mandatorio",
                                                  "path": "/api/prodotti",
                                                  "status": "400 BAD_REQUEST",
                                                  "timestamp": "2026-12-11T19:40:36.8635026"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "409",
                            description = "Codice inserito non disponibile",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "error": "Conflict",
                                                  "message": "Prodotto con codice: PROD-001 esiste già",
                                                  "path": "/api/prodotti",
                                                  "status": "409 CONFLICT",
                                                  "timestamp": "2026-12-11T19:43:47.8224142"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<GetProdottoResponse> createProdotto(@Valid @RequestBody CreateProdottoRequest request);

    @Operation(summary = "Get Prodotto", description = "Endpoint usato per recuperare dettagli di un prodotto in base al suo id")
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Prodotto recuperato correttamente",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "cap": "20100",
                                                  "citta": "Milano",
                                                  "cognome": "Viola",
                                                  "email": "waluigi.viola@email.it",
                                                  "id": 7,
                                                  "indirizzo": "Via Roma 10",
                                                  "nome": "Waluigi",
                                                  "telefono": "3331234568"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = GetProdottoResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Bad request",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "error": "Bad Request",
                                                  "message": "Il type del campo: 'id' è errato",
                                                  "path": "/api/prodotti/a",
                                                  "status": "400 BAD_REQUEST",
                                                  "timestamp": "2026-12-11T19:27:50.8825994"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Cliente non trovato",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "error": "Not Found",
                                                  "message": "Prodotto con codice: 20 non èesiste",
                                                  "path": "/api/prodotti/20",
                                                  "status": "404 NOT_FOUND",
                                                  "timestamp": "2026-12-11T19:28:16.732292"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<GetProdottoResponse> getProdottoById(@PathVariable Long id);

    @Operation(summary = "Get Prodotti", description = "Endpoint usato per recuperare dettagli di tutti i prodotti")
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Prodotti recuperati correttamente",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                [
                                                  {
                                                    "codice": "PROD-001",
                                                    "descrizione": "Notebook 16 GB RAM",
                                                    "disponibile": true,
                                                    "id": 1,
                                                    "nome": "Notebook",
                                                    "prezzo": 899.9
                                                  },
                                                  {
                                                    "codice": "PROD-002",
                                                    "descrizione": "Poco X3 16 GB RAM",
                                                    "disponibile": true,
                                                    "id": 2,
                                                    "nome": "Poco X3",
                                                    "prezzo": 650.9
                                                  }
                                                ]
                                            """
                                    ),
                                    schema = @Schema(type = "array", implementation = GetProdottoResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<List<GetProdottoResponse>> getProdotti();
}
