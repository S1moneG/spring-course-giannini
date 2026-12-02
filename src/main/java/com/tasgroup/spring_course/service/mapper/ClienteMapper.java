package com.tasgroup.spring_course.service.mapper;

import com.tasgroup.spring_course.controller.model.CreateClienteRequest;
import com.tasgroup.spring_course.controller.model.GetClienteResponse;
import com.tasgroup.spring_course.repository.model.ClienteEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class ClienteMapper {

    public abstract ClienteEntity createRequestToEntity(CreateClienteRequest createClienteRequest);

    public abstract GetClienteResponse entityToResponse(ClienteEntity clienteEntity);

}
