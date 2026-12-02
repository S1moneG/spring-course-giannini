package com.tasgroup.spring_course.repository.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "prodotto")
@Data
@NoArgsConstructor
public class ProdottoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String codice;

    @Column(nullable = false)
    private String nome;

    private String descrizione;

    @Positive
    private Double prezzo;

    @Column(nullable = false)
    private Boolean disponibile;
}
