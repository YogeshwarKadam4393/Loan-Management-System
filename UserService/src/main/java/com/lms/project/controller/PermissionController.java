package com.lms.project.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lms.project.dto.request.CreatePermissionRequest;
import com.lms.project.dto.request.UpdatePermissionRequest;
import com.lms.project.dto.response.ApiResponse;
import com.lms.project.dto.response.PermissionResponse;
import com.lms.project.service.PermissionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/permission")
@RequiredArgsConstructor
@Slf4j
public class PermissionController {

    private final PermissionService permissionService;


    // ================= CREATE PERMISSION =================

    @PostMapping("/createPermission")
    public ResponseEntity<PermissionResponse> createPermission(
            @Valid @RequestBody CreatePermissionRequest request) {

        log.info("Permission creation request received");

        PermissionResponse response = permissionService.createPermission(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    // ================= GET ALL PERMISSIONS =================

    @GetMapping("/getAllPermissions")
    public ResponseEntity<List<PermissionResponse>> getAllPermissions() {

        log.info("Request received to fetch all permissions");

        List<PermissionResponse> response = permissionService.getAllPermissions();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= GET PERMISSION BY ID =================

    @GetMapping("/getPermissionById/{id}")
    public ResponseEntity<PermissionResponse> getPermissionById(
            @PathVariable Long id) {

        log.info("Request received to fetch permission ID: {}", id);

        PermissionResponse response = permissionService.getPermissionById(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= UPDATE PERMISSION =================

    @PutMapping("/updatePermission/{id}")
    public ResponseEntity<PermissionResponse> updatePermission(
            @PathVariable Long id,
            @Valid @RequestBody UpdatePermissionRequest request) {

        log.info("Request received to update permission ID: {}", id);

        PermissionResponse response = permissionService.updatePermission(id, request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= ACTIVATE PERMISSION =================

    @PutMapping("/activatePermission/{id}")
    public ResponseEntity<ApiResponse> activatePermission(
            @PathVariable Long id) {

        log.info("Request received to activate permission ID: {}", id);

        ApiResponse response = permissionService.activatePermission(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= DEACTIVATE PERMISSION =================

    @PutMapping("/deactivatePermission/{id}")
    public ResponseEntity<ApiResponse> deactivatePermission(
            @PathVariable Long id) {

        log.info("Request received to deactivate permission ID: {}", id);

        ApiResponse response = permissionService.deactivatePermission(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= DELETE PERMISSION =================

    @DeleteMapping("/deletePermission/{id}")
    public ResponseEntity<ApiResponse> deletePermission(
            @PathVariable Long id) {

        log.info("Request received to delete permission ID: {}", id);

        ApiResponse response = permissionService.deletePermission(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}