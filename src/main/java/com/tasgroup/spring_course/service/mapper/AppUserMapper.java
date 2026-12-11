package com.tasgroup.spring_course.service.mapper;

import com.tasgroup.spring_course.controller.model.GetAppUserResponse;
import com.tasgroup.spring_course.repository.model.AppUserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class AppUserMapper {

    public abstract GetAppUserResponse entityToResponse(AppUserEntity appUserEntity);

}
