package com.tasgroup.spring_course.controller.model;

import com.tasgroup.spring_course.utils.enumerations.OperazioniOrdine;
import com.tasgroup.spring_course.utils.enumerations.OrdineStato;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class GetOrdineHistoryResponse {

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
