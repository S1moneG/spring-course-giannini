package com.tasgroup.spring_course.controller.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@JsonIgnoreProperties()
public class GetClienteResponse {

    @Schema(
            description = "Id del cliente",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull
    private Long id;

    @Schema(
            description = "Nome del cliente",
            example = "Luigi",
            requiredMode = Schema.RequiredMode.REQUIRED,
            minLength = 2,
            maxLength = 50
    )
    @NotBlank(message = "il campo nome è mandatorio")
    @Size(min = 2, max = 50, message = "nome deve avere lunghezza compresa tra 2-50")
    private String nome;

    @Schema(
            description = "Cognome del cliente",
            example = "Verdi",
            requiredMode = Schema.RequiredMode.REQUIRED,
            minLength = 2,
            maxLength = 50
    )
    @NotBlank(message = "il campo cognome è mandatorio")
    @Size(min = 2, max = 50, message = "cognome deve avere lunghezza compresa tra 2-50")
    private String cognome;

    @Schema(
            description = "Email del cliente",
            example = "simo.g@gmail.com",
            requiredMode = Schema.RequiredMode.REQUIRED,
            maxLength = 100
    )
    @NotBlank(message = "il campo email è mandatorio")
    @Email(message = "email inserita non è valida")
    private String email;

    @Schema(
            description = "Telefono del cliente",
            example = "3455567833",
            maxLength = 20
    )
    @Size(max = 20, message = "telefono può avere lunghezza massima 20")
    private String telefono;

    @Schema(
            description = "Via dove spedire l'ordine",
            example = "Via Vittorio 25",
            requiredMode = Schema.RequiredMode.REQUIRED,
            minLength = 5,
            maxLength = 120
    )
    @NotBlank(message = "il campo indirizzoSpedizione è mandatorio")
    private String indirizzo;

    @Schema(
            description = "Citta dove spedire l'ordine",
            example = "Milano",
            requiredMode = Schema.RequiredMode.REQUIRED,
            minLength = 2,
            maxLength = 50
    )
    @NotBlank(message = "il campo cittaSpedizione è mandatorio")
    @Size(min = 2, max = 50, message = "citta deve avere lunghezza compresa tra 2-50")
    private String citta;

    @Schema(
            description = "Cap della citta",
            example = "20019",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "il campo cap è mandatorio")
    @Pattern(regexp = "^[0-9]{5}$", message = "cap inserito non è valido")
    private String cap;
}
