package com.lms.project.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.lms.project.dto.request.CreateRoleRequest;
import com.lms.project.dto.request.UpdateRoleRequest;
import com.lms.project.dto.response.RoleResponse;
import com.lms.project.entity.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    Role toEntity(CreateRoleRequest request);

    Role toEntity(UpdateRoleRequest request);

    RoleResponse toResponse(Role role);

    List<RoleResponse> toResponseList(List<Role> roles);

}