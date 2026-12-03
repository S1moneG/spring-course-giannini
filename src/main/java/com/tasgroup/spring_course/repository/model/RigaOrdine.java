package com.tasgroup.spring_course.repository.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "riga_ordine")
@Data
@NoArgsConstructor
public class RigaOrdine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(1)
    @Max(999)
    private Integer quantita;

    private Double prezzoUnitario;

    private Double totaleRiga;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prodotto_id")
    private ProdottoEntity prodotto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ordine_id")
    @ToString.Exclude
    private OrdineEntity ordine;
}
