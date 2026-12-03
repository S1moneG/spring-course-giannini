package com.tasgroup.spring_course.service.mapper;

import com.tasgroup.spring_course.controller.model.CreateOrdineRequest;
import com.tasgroup.spring_course.controller.model.GetOrdineResponse;
import com.tasgroup.spring_course.repository.model.OrdineEntity;
import com.tasgroup.spring_course.repository.model.RigaOrdine;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class OrdineMapper {

    public abstract OrdineEntity createOrdineRequestMapper(CreateOrdineRequest createOrdineRequest);

    @Mapping(
            target = "prodotti",
            source = "righeOrdine"
    )
    public abstract GetOrdineResponse createOrdineResponseMapper(OrdineEntity savedOrdineEntity);

    public abstract List<GetOrdineResponse.RigaOrdine> mapProdotti(List<RigaOrdine> righeOrdineEntity);

    @Mapping(
            target = "nome",
            source = "prodotto.nome"
    )
    @Mapping(
            target = "prodottoId",
            source = "prodotto.id"
    )
    public abstract GetOrdineResponse.RigaOrdine mapProdotto(RigaOrdine rigaOrdine);

}
