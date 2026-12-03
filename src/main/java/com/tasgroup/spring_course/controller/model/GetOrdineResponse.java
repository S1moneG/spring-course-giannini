package com.tasgroup.spring_course.controller.model;

import com.tasgroup.spring_course.utils.enumerations.OrdineStato;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class GetOrdineResponse {

    @Schema(
            description = "Id del ordine creato",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull
    private Long id;

    @Schema(
            description = "Codice del ordine creato",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank
    private String codiceOrdine;

    @Schema(
            description = "Data creazione ordine",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED,
            type = "string",
            format = "date-time"
    )
    @NotNull
    private LocalDateTime dataOrdine;

    @Schema(
            description = "Stato del ordine",
            example = "RICEVUTO",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull
    private OrdineStato stato;

    @Schema(
            description = "Totale costo del ordine",
            example = "RICEVUTO",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull
    private double totale;

    private Cliente cliente;

    private List<RigaOrdine> prodotti;

    @Data
    public static class RigaOrdine {
        @Schema(
                description = "Id del prodotto",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        private Long prodottoId;

        @Schema(
                description = "Nome del prodotto",
                example = "Poco X3",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        private String nome;

        @Schema(
                description = "Quantita del prodotto",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        private int quantita;

        @Schema(
                description = "Prezzo di un singolo prodotto",
                example = "1.00",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        private double prezzoUnitario;

        @Schema(
                description = "Prezzo totale di una riga",
                example = "99.00",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        private double totaleRiga;
    }

    @Data
    public static class Cliente {
        @Schema(
                description = "Id del cliente che ha creato l'ordine",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        private Long Id;

        @Schema(
                description = "Nome del cliente",
                example = "Poco X3",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        private String nome;

        @Schema(
                description = "Cognome del cliente",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        private String cognome;
    }
}
