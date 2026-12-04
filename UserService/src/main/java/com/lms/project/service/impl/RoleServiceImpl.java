package com.lms.project.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lms.project.dto.request.CreateRoleRequest;
import com.lms.project.dto.request.UpdateRoleRequest;
import com.lms.project.dto.response.ApiResponse;
import com.lms.project.dto.response.RoleResponse;
import com.lms.project.entity.Role;
import com.lms.project.exception.DuplicateResourceException;
import com.lms.project.exception.ResourceNotFoundException;
import com.lms.project.mapper.RoleMapper;
import com.lms.project.repository.RoleRepository;
import com.lms.project.service.RoleService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    @Override
    public RoleResponse createRole(CreateRoleRequest request) {

        log.info("Creating role : {}", request.getRoleName());

        if (roleRepository.existsByRoleName(request.getRoleName())) {
            throw new DuplicateResourceException(
                    "Role already exists : " + request.getRoleName());
        }

        Role role = roleMapper.toEntity(request);

        role.setActive(true);

        role = roleRepository.save(role);

        log.info("Role created successfully with id : {}", role.getId());

        return roleMapper.toResponse(role);
    }

    @Override
    public RoleResponse updateRole(Long id,
                                   UpdateRoleRequest request) {

        log.info("Updating role : {}", id);

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role not found with id : " + id));

        if (!role.getRoleName().equals(request.getRoleName())
                && roleRepository.existsByRoleName(request.getRoleName())) {

            throw new DuplicateResourceException(
                    "Role already exists : " + request.getRoleName());
        }

        role.setRoleName(request.getRoleName());
        role.setDescription(request.getDescription());

        role = roleRepository.save(role);

        log.info("Role updated successfully : {}", id);

        return roleMapper.toResponse(role);
    }

    @Override
    @Transactional(readOnly = true)
    public RoleResponse getRoleById(Long id) {

        log.info("Fetching role : {}", id);

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role not found with id : " + id));

        return roleMapper.toResponse(role);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoleResponse> getAllRoles() {

        log.info("Fetching all roles");

        return roleRepository.findAll()
                .stream()
                .map(roleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ApiResponse activateRole(Long id) {

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role not found with id : " + id));

        role.setActive(true);

        roleRepository.save(role);

        return ApiResponse.builder()
                .status(200)
                .message("Role activated successfully.")
                .timestamp(LocalDateTime.now())
                .build();
    }

    @Override
    public ApiResponse deactivateRole(Long id) {

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role not found with id : " + id));

        role.setActive(false);

        roleRepository.save(role);

        return ApiResponse.builder()
                .status(200)
                .message("Role deactivated successfully.")
                .timestamp(LocalDateTime.now())
                .build();
    }

    @Override
    public ApiResponse deleteRole(Long id) {

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role not found with id : " + id));

        role.setActive(false);

        roleRepository.save(role);

        return ApiResponse.builder()
                .status(200)
                .message("Role deleted successfully.")
                .timestamp(LocalDateTime.now())
                .build();
    }

}