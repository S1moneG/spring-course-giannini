package com.tasgroup.spring_course.service;

import com.tasgroup.spring_course.controller.model.GetOrdineHistoryResponse;
import com.tasgroup.spring_course.controller.model.GetOrdineResponse;
import com.tasgroup.spring_course.exception.MyAppException;
import com.tasgroup.spring_course.repository.OrdineHistoryMongoRepository;
import com.tasgroup.spring_course.repository.model.OrdineEntity;
import com.tasgroup.spring_course.repository.model.OrdineHistory;
import com.tasgroup.spring_course.service.mapper.OrdineHistoryMapper;
import com.tasgroup.spring_course.utils.enumerations.OperazioniOrdine;
import com.tasgroup.spring_course.utils.enumerations.OrdineStato;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class OrdineHistoryService {

    private final OrdineHistoryMongoRepository ordineHistoryMongoRepository;
    private final OrdineHistoryMapper ordineHistoryMapper;

    public void createOrdineHistory(OrdineEntity ordineEntity, OperazioniOrdine operazioniOrdine, OrdineStato vecchioStato) {
        OrdineHistory ordineHistory = new OrdineHistory();

        ordineHistory.setOrdineId(ordineEntity.getId());
        ordineHistory.setCodiceOrdine(ordineEntity.getCodiceOrdine());
        ordineHistory.setUsername(ordineEntity.getCliente().getNome());
        ordineHistory.setOperazione(operazioniOrdine);
        if (vecchioStato != null) {
            ordineHistory.setStatoPrecedente(vecchioStato);
            ordineHistory.setStatoNuovo(ordineEntity.getStato());
        }
        ordineHistory.setTimestamp(LocalDateTime.now());

        switch (operazioniOrdine) {
            case CREAZIONE -> ordineHistory.setDescrizione("Ordine con id " + ordineEntity.getId() + " creato");
            case CAMBIO_STATO -> ordineHistory.setDescrizione("Ordine con id " + ordineEntity.getId() + " cambiato stato " + vecchioStato + "->" + ordineEntity.getStato());
            case ANNULLAMENTO -> ordineHistory.setDescrizione("Ordine con id " + ordineEntity.getId() + " annullato");
        }

        ordineHistoryMongoRepository.save(ordineHistory);
    }

    public List<GetOrdineHistoryResponse> getOrdineHistory(Long ordineId) {
        List<OrdineHistory> ordineHistoryEntityList = ordineHistoryMongoRepository.findByOrdineId(ordineId).orElseThrow(
                () -> new MyAppException("Ordine con id + " + ordineId + " non ha history", HttpStatus.NOT_FOUND)
        );

        List<GetOrdineHistoryResponse> ordineHistoryResponseList = new ArrayList<>();
        for (OrdineHistory ordineHistoryEntity : ordineHistoryEntityList) {
            GetOrdineHistoryResponse getOrdineHistoryResponse = ordineHistoryMapper.entityToDto(ordineHistoryEntity);
            ordineHistoryResponseList.add(getOrdineHistoryResponse);
        }

        return ordineHistoryResponseList;
    }
}
