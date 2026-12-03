package com.tasgroup.spring_course.controller.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = false)
public class CreateOrdineRequest {

    @Schema(
            description = "Id del cliente a cui associare l'ordine",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "il campo clienteId è mandatorio")
    private Long clienteId;

    @Schema(
            description = "Lista prodotti da inserire nel ordine",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "il campo prodotti è mandatorio")
    private List<Prodotto> prodotti;

    @Data
    public static class Prodotto {
        @Schema(
                description = "Id del prodotto",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull(message = "il campo prodotti.prodottoId è mandatorio")
        private Long prodottoId;

        @Schema(
                description = "Quantita del prodotto per singolo ordine",
                example = "99",
                requiredMode = Schema.RequiredMode.REQUIRED,
                minimum = "1",
                maximum = "99"
        )
        @NotNull(message = "il campo prodotto.quantita è mandatorio")
        private int quantita;
    }

}
