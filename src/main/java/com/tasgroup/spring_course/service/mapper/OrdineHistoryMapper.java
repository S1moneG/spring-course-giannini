package com.tasgroup.spring_course.service.mapper;

import com.tasgroup.spring_course.controller.model.GetOrdineHistoryResponse;
import com.tasgroup.spring_course.repository.model.OrdineHistory;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class OrdineHistoryMapper {

    public abstract GetOrdineHistoryResponse entityToDto(OrdineHistory ordineHistory);

}
