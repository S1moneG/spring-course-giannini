package com.tasgroup.spring_course.controller.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@JsonIgnoreProperties()
public class GetProdottoResponse {

    @Schema(
            description = "Id del prodotto",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull
    private Long id;

    @Schema(
            description = "codice del prodotto",
            example = "PROD-001",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "il campo codice è mandatorio")
    private String codice;

    @Schema(
            description = "Nome del prodotto",
            example = "Poco X3 Pro",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "il campo nome è mandatorio")
    private String nome;

    @Schema(
            description = "descrizione del prodotto",
            example = "Telefono marca Poco",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String descrizione;

    @Schema(
            description = "prezzo del prodotto",
            example = "11.11"
    )
    @Positive
    private Double prezzo;

    @Schema(
            description = "Indica se il prodotto è disponibile per l'ordine",
            example = "true",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "il campo disponibile è mandatorio")
    private Boolean disponibile;
}
