package com.lms.project.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.springframework.stereotype.Service;

import com.lms.project.dto.request.CreatePermissionRequest;
import com.lms.project.dto.request.UpdatePermissionRequest;
import com.lms.project.dto.response.PermissionResponse;
import com.lms.project.entity.Permission;

@Mapper(componentModel = "spring")
@Service
public interface PermissionMapper {

    Permission toEntity(CreatePermissionRequest request);

    Permission toEntity(UpdatePermissionRequest request);

    PermissionResponse toResponse(Permission permission);

    List<PermissionResponse> toResponseList(List<Permission> permissions);

}