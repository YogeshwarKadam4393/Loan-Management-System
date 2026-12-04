package com.lms.project.service;

import java.util.List;

import com.lms.project.dto.request.CreateRoleRequest;
import com.lms.project.dto.request.UpdateRoleRequest;
import com.lms.project.dto.response.ApiResponse;
import com.lms.project.dto.response.RoleResponse;

public interface RoleService {

    RoleResponse createRole(CreateRoleRequest request);

    RoleResponse updateRole(Long id, UpdateRoleRequest request);

    RoleResponse getRoleById(Long id);

    List<RoleResponse> getAllRoles();

    ApiResponse activateRole(Long id);

    ApiResponse deactivateRole(Long id);

    ApiResponse deleteRole(Long id);

}