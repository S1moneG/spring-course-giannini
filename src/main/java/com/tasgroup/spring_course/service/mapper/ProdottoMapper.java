package com.tasgroup.spring_course.service.mapper;

import com.tasgroup.spring_course.controller.model.CreateProdottoRequest;
import com.tasgroup.spring_course.controller.model.GetProdottoResponse;
import com.tasgroup.spring_course.repository.model.ProdottoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class ProdottoMapper {

    public abstract ProdottoEntity createRequestToEntity(CreateProdottoRequest createProdottoRequest);

    public abstract GetProdottoResponse entityToResponse(ProdottoEntity prodottoEntity);

}
