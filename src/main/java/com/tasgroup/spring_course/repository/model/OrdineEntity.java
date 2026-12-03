package com.tasgroup.spring_course.repository.model;

import com.tasgroup.spring_course.utils.enumerations.OrdineStato;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ordini")
@Data
@NoArgsConstructor
public class OrdineEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 30)
    @Size(min = 20, max = 30)
    private String codiceOrdine;

    @Column(nullable = false)
    @Positive
    private double totale;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrdineStato stato;

    @Column(nullable = false)
    private LocalDateTime dataOrdine;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private ClienteEntity cliente;

    @OneToMany(mappedBy = "ordine", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    List<RigaOrdine> righeOrdine = new ArrayList<>();

    public void addRigaOrdine(RigaOrdine rigaOrdine) {
        righeOrdine.add(rigaOrdine);
        rigaOrdine.setOrdine(this);
    }

    public interface OrdineStatoCountProjection {
        OrdineStato getStato();
        Long getNumeroOrdini();
    }
}
