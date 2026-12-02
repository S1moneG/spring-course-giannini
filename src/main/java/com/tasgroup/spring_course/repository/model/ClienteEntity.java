package com.tasgroup.spring_course.repository.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cliente")
@Data
@NoArgsConstructor
public class ClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    @Size(min = 2, max = 50)
    private String nome;

    @Column(nullable = false, length = 50)
    @Size(min = 2, max = 50)
    private String cognome;

    @Column(nullable = false, unique = true)
    @Email
    private String email;

    @Column(nullable = false, length = 20)
    @Size(max = 20)
    private String telefono;

    @Column(nullable = false)
    private String indirizzo;

    @Column(nullable = false)
    private String citta;

    @Column(nullable = false, length = 5)
    @Size(min = 5, max = 5)
    private String cap;

    /*@OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrdineEntity> ordini = new ArrayList<>();*/
}
