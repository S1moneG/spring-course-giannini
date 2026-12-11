package com.tasgroup.spring_course.controller.Interfaces;

import com.tasgroup.spring_course.controller.advice.model.ApiErrorResponse;
import com.tasgroup.spring_course.controller.model.GetAppUserResponse;
import com.tasgroup.spring_course.controller.model.GetProdottoResponse;
import com.tasgroup.spring_course.controller.model.RegisterRequest;
import com.tasgroup.spring_course.controller.model.RegisterResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RequestBody;

public interface RegisterApi {

    @Operation(summary = "Post User", description = "Endpoint usato per la creazione di un user")
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "User creato correttamente",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "enabled": true,
                                                  "role": "USER",
                                                  "username": "mario.rossi@email.it"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = RegisterResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "409",
                            description = "Username inserito non disponibile",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "error": "Conflict",
                                                  "message": "Username già utilizzato",
                                                  "path": "/api/auth/register",
                                                  "status": "409 CONFLICT",
                                                  "timestamp": "2026-12-11T20:43:09.0390203"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = ApiErrorResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest request);

    @Operation(summary = "Get User", description = "Endpoint usato per dettagli dello user attivo")
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "User trovato",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    examples = @ExampleObject(
                                            """
                                                {
                                                  "enabled": true,
                                                  "role": "USER",
                                                  "username": "mario.rossi@email.it"
                                                }
                                            """
                                    ),
                                    schema = @Schema(implementation = GetAppUserResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<GetAppUserResponse> me(Authentication authentication);
}
