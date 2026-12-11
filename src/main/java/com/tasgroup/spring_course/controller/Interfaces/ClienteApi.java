package com.tasgroup.spring_course.controller.Interfaces;

import com.tasgroup.spring_course.controller.advice.model.ApiErrorResponse;
import com.tasgroup.spring_course.controller.model.CreateClienteRequest;
import com.tasgroup.spring_course.controller.model.GetClienteResponse;
import com.tasgroup.spring_course.controller.model.GetOrdineResponse;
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

public interface ClienteApi {
    @Operation(summary = "Post Cliente", description = "Endpoint usato per la creazione di un cliente")
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Cliente creato correttamente",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "cap": "20100",
                                                  "citta": "Milano",
                                                  "cognome": "dino",
                                                  "email": "yoshi.dino@email.it",
                                                  "id": 13,
                                                  "indirizzo": "Via Roma 10",
                                                  "nome": "Yoshi",
                                                  "telefono": "3331234568"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = GetClienteResponse.class)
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
                                                  "message": "email inserita non è valida",
                                                  "path": "/api/clienti",
                                                  "status": "400 BAD_REQUEST",
                                                  "timestamp": "2026-12-11T19:25:51.4005513"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "409",
                            description = "Email inserita non disponibile",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "error": "Conflict",
                                                  "message": "Email: yoshi.dino@email.it non disponibile",
                                                  "path": "/api/clienti",
                                                  "status": "409 CONFLICT",
                                                  "timestamp": "2026-12-11T19:26:32.8466641"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<GetClienteResponse> createCliente(@Valid @RequestBody CreateClienteRequest request);

    @Operation(summary = "Get Cliente", description = "Endpoint usato per recuperare dettagli di un cliente in base al id")
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Cliente recuperato correttamente",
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
                                    schema = @Schema(implementation = GetClienteResponse.class)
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
                                                  "path": "/api/clienti/a",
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
                                                  "message": "Cliente con id: 20 non è esiste",
                                                  "path": "/api/clienti/20",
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
    ResponseEntity<GetClienteResponse> getClienteById(@PathVariable Long id);

    @Operation(summary = "Get Clienti", description = "Endpoint usato per recuperare dettagli di tutti i clienti")
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Clienti recuperati correttamente",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                [
                                                  {
                                                    "cap": "20100",
                                                    "citta": "Milano",
                                                    "cognome": "Rossi",
                                                    "email": "mario.rossi@email.it",
                                                    "id": 4,
                                                    "indirizzo": "Via Roma 10",
                                                    "nome": "Mario",
                                                    "telefono": "3331234567"
                                                  },
                                                  {
                                                    "cap": "20100",
                                                    "citta": "Milano",
                                                    "cognome": "Verdi",
                                                    "email": "luigi.verdi@email.it",
                                                    "id": 5,
                                                    "indirizzo": "Via Roma 11",
                                                    "nome": "Luigi",
                                                    "telefono": "3331234568"
                                                  }
                                                ]
                                            """
                                    ),
                                    schema = @Schema(type = "array", implementation = GetClienteResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<List<GetClienteResponse>> getClienti();
}
