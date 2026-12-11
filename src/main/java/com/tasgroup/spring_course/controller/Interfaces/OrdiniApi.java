package com.tasgroup.spring_course.controller.Interfaces;

import com.tasgroup.spring_course.controller.advice.model.ApiErrorResponse;
import com.tasgroup.spring_course.controller.model.CreateOrdineRequest;
import com.tasgroup.spring_course.controller.model.GetOrdineHistoryResponse;
import com.tasgroup.spring_course.controller.model.GetOrdineResponse;
import com.tasgroup.spring_course.controller.model.PatchOrdineRequest;
import com.tasgroup.spring_course.repository.model.OrdineEntity;
import com.tasgroup.spring_course.utils.enumerations.OrdineStato;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface OrdiniApi {

    @Operation(summary = "Post Ordine", description = "Endpoint usato per la creazione di un ordine")
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Ordine creato correttamente",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                   "cliente": {
                                                     "Id": 5,
                                                     "cognome": "Verdi",
                                                     "nome": "Luigi"
                                                   },
                                                   "codiceOrdine": "163c8a8be58049d3b5d550ba8fe481",
                                                   "dataOrdine": "2026-12-11T17:30:10.3795452",
                                                   "id": 14,
                                                   "prodotti": [
                                                     {
                                                       "nome": "Poco X3",
                                                       "prezzoUnitario": 650.9,
                                                       "prodottoId": 2,
                                                       "quantita": 1,
                                                       "totaleRiga": 650.9
                                                     }
                                                   ],
                                                   "stato": "RICEVUTO",
                                                   "totale": 650.9
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = GetOrdineResponse.class)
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
                                                  "message": "deve essere inferiore o uguale a 99",
                                                  "path": "/api/ordini",
                                                  "status": "400 BAD_REQUEST",
                                                  "timestamp": "2026-12-11T18:30:11.0628147"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Uno degli id inseriti non esiste",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "error": "Not Found",
                                                  "message": "Prodotto con id: 10 non esiste",
                                                  "path": "/api/ordini",
                                                  "status": "404 NOT_FOUND",
                                                  "timestamp": "2026-12-11T18:31:40.8561085"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<GetOrdineResponse> postOrdine(@Valid @RequestBody CreateOrdineRequest createOrdineRequest);




    @Operation(summary = " ADMIN Get Ordine by Id", description =
            "Endpoint esclusivo per gli ADMIN, usato per recuperare i dettagli di un ordine tramite id dello stesso"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Ordine recuperato correttamente",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "cliente": {
                                                    "Id": 4,
                                                    "cognome": "Rossi",
                                                    "nome": "Mario"
                                                  },
                                                  "codiceOrdine": "7358b25b88394e85ac4c109d0bb8f1",
                                                  "dataOrdine": "2026-12-03T17:16:51.285162",
                                                  "id": 6,
                                                  "prodotti": [
                                                    {
                                                      "nome": "Notebook",
                                                      "prezzoUnitario": 899.9,
                                                      "prodottoId": 1,
                                                      "quantita": 2,
                                                      "totaleRiga": 1799.8
                                                    },
                                                    {
                                                      "nome": "Poco X3",
                                                      "prezzoUnitario": 650.9,
                                                      "prodottoId": 2,
                                                      "quantita": 1,
                                                      "totaleRiga": 650.9
                                                    }
                                                  ],
                                                  "stato": "ANNULLATO",
                                                  "totale": 2450.7
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = GetOrdineResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "campo id non è valido",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "error": "Bad Request",
                                                  "message": "Il type del campo: 'id' è errato",
                                                  "path": "/api/ordini/a",
                                                  "status": "400 BAD_REQUEST",
                                                  "timestamp": "2026-11-05T14:23:57.5390224"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "ordine non trovato",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "error": "Not Found",
                                                  "message": "Ordine con id: 9 non esiste",
                                                  "path": "/api/ordini/9",
                                                  "status": "404 NOT_FOUND",
                                                  "timestamp": "2026-11-05T14:25:43.5384221"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<GetOrdineResponse> getOrdine(
            @Parameter(
                    description = "Id del ordine",
                    example = "1",
                    required = true
            )
            @PathVariable Long id
    );




    @Operation(summary = "ADMIN Get Ordini", description =
            "Endpoint esclusivo per gli ADMIN, usato per recuperare tutti gli ordini, " +
                    "è possibile filtrare tramite stato")
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Ordini recuperati correttamente",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                [
                                                    {
                                                        "cliente": {
                                                          "Id": 6,
                                                          "cognome": "Giallo",
                                                          "nome": "Wario"
                                                        },
                                                        "codiceOrdine": "5903c43c1b2a450691218196e3adf2",
                                                        "dataOrdine": "2026-12-03T17:28:14.750757",
                                                        "id": 9,
                                                        "prodotti": [
                                                          {
                                                            "nome": "Notebook",
                                                            "prezzoUnitario": 899.9,
                                                            "prodottoId": 1,
                                                            "quantita": 2,
                                                            "totaleRiga": 1799.8
                                                          },
                                                          {
                                                            "nome": "Poco X3",
                                                            "prezzoUnitario": 650.9,
                                                            "prodottoId": 2,
                                                            "quantita": 3,
                                                            "totaleRiga": 1952.7
                                                          }
                                                        ],
                                                        "stato": "SPEDITO",
                                                        "totale": 3752.5
                                                      }
                                                  ]
                                            """
                                    ),
                                    schema = @Schema(type = "array", implementation = GetOrdineResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Errore nella request",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "error": "Bad Request",
                                                  "message": "Il campo: 'stato' ha un valore non previsto",
                                                  "path": "/api/ordini",
                                                  "status": "400 BAD_REQUEST",
                                                  "timestamp": "2026-11-05T14:27:10.2882007"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<List<GetOrdineResponse>> getOrdini(
            @Parameter(
                description = "stato degli ordini da recuperare",
                example = "RICEVUTO",
                required = true
            )
            @RequestParam OrdineStato stato
    );




    @Operation(summary = "ADMIN Patch Ordine by Id",
            description =
                    """
                            Endpoint esclusivo per gli ADMIN, usato per aggiornare stato di un ordine tramite id dello stesso. Dettagli sulle possibili transizioni:
                            • RICEVUTO → IN_LAVORAZIONE oppure ANNULLATO.
                            • IN_LAVORAZIONE → SPEDITO oppure ANNULLATO.
                            • SPEDITO e ANNULLATO sono stati finali.
                    """
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Ordine aggiornato correttamente",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "cliente": {
                                                    "Id": 5,
                                                    "cognome": "Verdi",
                                                    "nome": "Luigi"
                                                  },
                                                  "codiceOrdine": "163c8a8be58049d3b5d550ba8fe481",
                                                  "dataOrdine": "2026-12-11T17:30:10.379545",
                                                  "id": 14,
                                                  "prodotti": [
                                                    {
                                                      "nome": "Poco X3",
                                                      "prezzoUnitario": 650.9,
                                                      "prodottoId": 2,
                                                      "quantita": 1,
                                                      "totaleRiga": 650.9
                                                    }
                                                  ],
                                                  "stato": "IN_LAVORAZIONE",
                                                  "totale": 650.9
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = GetOrdineResponse.class)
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
                                                  "message": "Il campo: 'stato' ha un valore non previsto",
                                                  "path": "/api/ordini/1/stato",
                                                  "status": "400 BAD_REQUEST",
                                                  "timestamp": "2026-11-05T14:23:57.5390224"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "ordine non trovato",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "error": "Not Found",
                                                  "message": "Ordine con id: 9 non esiste",
                                                  "path": "/api/ordini/9/stato",
                                                  "status": "404 NOT_FOUND",
                                                  "timestamp": "2026-11-05T14:25:43.5384221"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "409",
                            description = "Conflitto tra vecchio e nuovo stato",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "error": "Conflict",
                                                  "message": "Transizione non consentita",
                                                  "path": "/api/ordini/9/stato",
                                                  "status": "409 CONFLICT",
                                                  "timestamp": "2026-11-05T14:25:43.5384221"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<GetOrdineResponse> patchOrdineStato(
            @Parameter(
                    description = "Id del ordine da aggiornare",
                    example = "1",
                    required = true
            )
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = """
                                Nuovo stato del ordine, valori accettati:
                                -IN_LAVORAZIONE
                                -RICEVUTO
                                -ANNULLATO
                            """,
                    required = true,
                    content = @Content(
                            schema = @Schema(
                                    implementation = OrdineStato.class,
                                    examples = "ANNULLATO"
                            )
                    )
            )
            @RequestBody PatchOrdineRequest request
    );




    @Operation(summary = "ADMIN Get statistiche by stato", description = "Endpoint esclusivo per gli ADMIN, usato per recuperare il numero totale di ordini per ogni stato")
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Statistiche recuperate",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                [
                                                  {
                                                    "numeroOrdini": 1,
                                                    "stato": "SPEDITO"
                                                  },
                                                  {
                                                    "numeroOrdini": 1,
                                                    "stato": "IN_LAVORAZIONE"
                                                  },
                                                  {
                                                    "numeroOrdini": 2,
                                                    "stato": "ANNULLATO"
                                                  },
                                                  {
                                                    "numeroOrdini": 1,
                                                    "stato": "RICEVUTO"
                                                  }
                                                ]
                                            """
                                    ),
                                    schema = @Schema(type = "array", implementation = OrdineEntity.OrdineStatoCountProjection.class)
                            )
                    )
            }
    )
    ResponseEntity<List<OrdineEntity.OrdineStatoCountProjection>> getSatisticheOrdineByStato();

    @Operation(summary = "ADMIN Get Ordini Cliente", description =
            "Endpoint esclusivo per gli ADMIN, usato per recuperare tutti gli ordini, " +
                    "associati ad un cliente")
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Ordini recuperati correttamente",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                [
                                                    {
                                                        "cliente": {
                                                          "Id": 6,
                                                          "cognome": "Giallo",
                                                          "nome": "Wario"
                                                        },
                                                        "codiceOrdine": "5903c43c1b2a450691218196e3adf2",
                                                        "dataOrdine": "2026-12-03T17:28:14.750757",
                                                        "id": 9,
                                                        "prodotti": [
                                                          {
                                                            "nome": "Notebook",
                                                            "prezzoUnitario": 899.9,
                                                            "prodottoId": 1,
                                                            "quantita": 2,
                                                            "totaleRiga": 1799.8
                                                          },
                                                          {
                                                            "nome": "Poco X3",
                                                            "prezzoUnitario": 650.9,
                                                            "prodottoId": 2,
                                                            "quantita": 3,
                                                            "totaleRiga": 1952.7
                                                          }
                                                        ],
                                                        "stato": "SPEDITO",
                                                        "totale": 3752.5
                                                      }
                                                  ]
                                            """
                                    ),
                                    schema = @Schema(type = "array", implementation = GetOrdineResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Bad Request",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "error": "Bad Request",
                                                  "message": "Il type del campo: 'clienteId' è errato",
                                                  "path": "/api/admin/ordini/clienti/a",
                                                  "status": "400 BAD_REQUEST",
                                                  "timestamp": "2026-12-11T18:44:09.8430163"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<List<GetOrdineResponse>> getOrdiniCliente(
            @Parameter(
                    description = "Id del cliente",
                    example = "1",
                    required = true
            )
            @PathVariable Long clienteId
    );

    @Operation(summary = "ADMIN Get Ordini Cliente", description =
            "Endpoint esclusivo per gli ADMIN, usato per recuperare lo storico di un ordine")
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Ordini recuperati correttamente",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                [
                                                      {
                                                        "codiceOrdine": "cb0a629f4bba4a2e9c6a9900f50193",
                                                        "descrizione": "Ordine con id 5 cambiato stato RICEVUTO->IN_LAVORAZIONE",
                                                        "id": "6b11f080506de9acd6663c64",
                                                        "operazione": "CAMBIO_STATO",
                                                        "ordineId": 5,
                                                        "statoNuovo": "IN_LAVORAZIONE",
                                                        "statoPrecedente": "RICEVUTO",
                                                        "timestamp": "2026-12-03T23:43:12.705",
                                                        "username": "Mario"
                                                      },
                                                      {
                                                        "codiceOrdine": "cb0a629f4bba4a2e9c6a9900f50193",
                                                        "descrizione": "Ordine con id 5 annullato",
                                                        "id": "6b11f6d65e4a2b0b8076aeb8",
                                                        "operazione": "ANNULLAMENTO",
                                                        "ordineId": 5,
                                                        "statoNuovo": "ANNULLATO",
                                                        "statoPrecedente": "IN_LAVORAZIONE",
                                                        "timestamp": "2026-12-04T00:10:14.973",
                                                        "username": "Mario"
                                                      }
                                                  ]
                                            """
                                    ),
                                    schema = @Schema(type = "array", implementation = GetOrdineHistoryResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<List<GetOrdineHistoryResponse>> getOrdineHistory(
            @Parameter(
                    description = "Id del ordine",
                    example = "1",
                    required = true
            )
            @PathVariable Long id
    );

    @Operation(summary = "USER Get Ordini", description =
            "Endpoint usato per recuperare tutti gli ordini associati allo user con cui si esegue la chiamata. " +
                    "NOTA: per funzionare lo user deve avere username = email di un cliente esistente")
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Ordini recuperati correttamente",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                [
                                                    {
                                                        "cliente": {
                                                          "Id": 6,
                                                          "cognome": "Giallo",
                                                          "nome": "Wario"
                                                        },
                                                        "codiceOrdine": "5903c43c1b2a450691218196e3adf2",
                                                        "dataOrdine": "2026-12-03T17:28:14.750757",
                                                        "id": 9,
                                                        "prodotti": [
                                                          {
                                                            "nome": "Notebook",
                                                            "prezzoUnitario": 899.9,
                                                            "prodottoId": 1,
                                                            "quantita": 2,
                                                            "totaleRiga": 1799.8
                                                          },
                                                          {
                                                            "nome": "Poco X3",
                                                            "prezzoUnitario": 650.9,
                                                            "prodottoId": 2,
                                                            "quantita": 3,
                                                            "totaleRiga": 1952.7
                                                          }
                                                        ],
                                                        "stato": "SPEDITO",
                                                        "totale": 3752.5
                                                      }
                                                  ]
                                            """
                                    ),
                                    schema = @Schema(type = "array", implementation = GetOrdineResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<List<GetOrdineResponse>> getUserOrdini(Authentication authentication);
}
