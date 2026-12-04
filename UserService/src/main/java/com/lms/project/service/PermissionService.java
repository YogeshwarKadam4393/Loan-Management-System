package com.lms.project.service;

import java.util.List;

import com.lms.project.dto.request.CreatePermissionRequest;
import com.lms.project.dto.request.UpdatePermissionRequest;
import com.lms.project.dto.response.ApiResponse;
import com.lms.project.dto.response.PermissionResponse;

public interface PermissionService {

    PermissionResponse createPermission(CreatePermissionRequest request);

    PermissionResponse updatePermission(Long id, UpdatePermissionRequest request);

    PermissionResponse getPermissionById(Long id);

    List<PermissionResponse> getAllPermissions();

    ApiResponse activatePermission(Long id);

    ApiResponse deactivatePermission(Long id);

    ApiResponse deletePermission(Long id);

}