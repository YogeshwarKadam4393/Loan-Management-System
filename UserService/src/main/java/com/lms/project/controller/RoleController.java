package com.lms.project.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lms.project.dto.request.CreateRoleRequest;
import com.lms.project.dto.request.UpdateRoleRequest;
import com.lms.project.dto.response.ApiResponse;
import com.lms.project.dto.response.RoleResponse;
import com.lms.project.service.RoleService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/role")
@RequiredArgsConstructor
@Slf4j
public class RoleController {

    private final RoleService roleService;


    // ================= CREATE ROLE =================

    @PostMapping("/createRole")
    public ResponseEntity<RoleResponse> createRole(
            @Valid @RequestBody CreateRoleRequest request) {

        log.info("Role creation request received");

        RoleResponse response = roleService.createRole(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    // ================= GET ALL ROLES =================

    @GetMapping("/getAllRoles")
    public ResponseEntity<List<RoleResponse>> getAllRoles() {

        log.info("Request received to fetch all roles");

        List<RoleResponse> response = roleService.getAllRoles();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= GET ROLE BY ID =================

    @GetMapping("/getRoleById/{id}")
    public ResponseEntity<RoleResponse> getRoleById(
            @PathVariable Long id) {

        log.info("Request received to fetch role ID: {}", id);

        RoleResponse response = roleService.getRoleById(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= UPDATE ROLE =================

    @PutMapping("/updateRole/{id}")
    public ResponseEntity<RoleResponse> updateRole(
            @PathVariable Long id,
            @Valid @RequestBody UpdateRoleRequest request) {

        log.info("Request received to update role ID: {}", id);

        RoleResponse response = roleService.updateRole(id, request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= ACTIVATE ROLE =================

    @PutMapping("/activateRole/{id}")
    public ResponseEntity<ApiResponse> activateRole(
            @PathVariable Long id) {

        log.info("Request received to activate role ID: {}", id);

        ApiResponse response = roleService.activateRole(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= DEACTIVATE ROLE =================

    @PutMapping("/deactivateRole/{id}")
    public ResponseEntity<ApiResponse> deactivateRole(
            @PathVariable Long id) {

        log.info("Request received to deactivate role ID: {}", id);

        ApiResponse response = roleService.deactivateRole(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= DELETE ROLE =================

    @DeleteMapping("/deleteRole/{id}")
    public ResponseEntity<ApiResponse> deleteRole(
            @PathVariable Long id) {

        log.info("Request received to delete role ID: {}", id);

        ApiResponse response = roleService.deleteRole(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}