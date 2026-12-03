package com.tasgroup.spring_course.repository.model;

import com.tasgroup.spring_course.utils.enumerations.OperazioniOrdine;
import com.tasgroup.spring_course.utils.enumerations.OrdineStato;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "ordineHistory")
@NoArgsConstructor
public class OrdineHistory {
    @Id
    private String id;

    private Long ordineId;

    private String codiceOrdine;

    private String username;

    private OperazioniOrdine operazione;

    private OrdineStato statoPrecedente;

    private OrdineStato statoNuovo;

    private String descrizione;

    private LocalDateTime timestamp;

}
