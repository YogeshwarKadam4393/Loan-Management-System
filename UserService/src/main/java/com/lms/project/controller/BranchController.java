package com.lms.project.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lms.project.dto.request.CreateBranchRequest;
import com.lms.project.dto.request.UpdateBranchRequest;
import com.lms.project.dto.response.ApiResponse;
import com.lms.project.dto.response.BranchResponse;
import com.lms.project.service.BranchService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/branch")
@RequiredArgsConstructor
@Slf4j
public class BranchController {

    private final BranchService branchService;


    // ================= CREATE BRANCH =================

    @PostMapping("/createBranch")
    public ResponseEntity<BranchResponse> createBranch(
            @Valid @RequestBody CreateBranchRequest request) {

        log.info("Branch creation request received: {}", request.getBranchName());

        BranchResponse response = branchService.createBranch(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    // ================= GET ALL BRANCHES =================

    @GetMapping("/getAllBranches")
    public ResponseEntity<List<BranchResponse>> getAllBranches() {

        log.info("Request received to fetch all branches");

        List<BranchResponse> response = branchService.getAllBranches();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= GET BRANCH BY ID =================

    @GetMapping("/getBranchById/{id}")
    public ResponseEntity<BranchResponse> getBranchById(
            @PathVariable Long id) {

        log.info("Request received to fetch branch ID: {}", id);

        BranchResponse response = branchService.getBranchById(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= UPDATE BRANCH =================

    @PutMapping("/updateBranch/{id}")
    public ResponseEntity<BranchResponse> updateBranch(
            @PathVariable Long id,
            @Valid @RequestBody UpdateBranchRequest request) {

        log.info("Request received to update branch ID: {}", id);

        BranchResponse response = branchService.updateBranch(id, request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= DELETE BRANCH =================

    @DeleteMapping("/deleteBranch/{id}")
    public ResponseEntity<ApiResponse> deleteBranch(
            @PathVariable Long id) {

        log.info("Request received to delete branch ID: {}", id);

        ApiResponse response = branchService.deleteBranch(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= ACTIVATE BRANCH =================

    @PutMapping("/activateBranch/{id}")
    public ResponseEntity<ApiResponse> activateBranch(
            @PathVariable Long id) {

        log.info("Request received to activate branch ID: {}", id);

        ApiResponse response = branchService.activateBranch(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= DEACTIVATE BRANCH =================

    @PutMapping("/deactivateBranch/{id}")
    public ResponseEntity<ApiResponse> deactivateBranch(
            @PathVariable Long id) {

        log.info("Request received to deactivate branch ID: {}", id);

        ApiResponse response = branchService.deactivateBranch(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}