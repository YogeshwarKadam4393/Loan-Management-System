package com.lms.project.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lms.project.dto.request.CreateBranchRequest;
import com.lms.project.dto.request.UpdateBranchRequest;
import com.lms.project.dto.response.ApiResponse;
import com.lms.project.dto.response.BranchResponse;
import com.lms.project.entity.Branch;
import com.lms.project.exception.DuplicateResourceException;
import com.lms.project.exception.ResourceNotFoundException;
import com.lms.project.mapper.BranchMapper;
import com.lms.project.repository.BranchRepository;
import com.lms.project.service.BranchService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;
    private final BranchMapper branchMapper;

    // Register New Branch
    @Override
    public BranchResponse createBranch(CreateBranchRequest request) {

        log.info("Registering new branch: {}", request.getBranchName());

        // Check Branch Name and City
        if (branchRepository.existsByBranchNameIgnoreCaseAndCityIgnoreCase(
                request.getBranchName(), request.getCity())) {

            throw new DuplicateResourceException(
                    "Branch already exists with this name and city.");
        }

        // Check IFSC Code
        String ifscCode = request.getIfscCode().trim().toUpperCase();

        if (branchRepository.existsByIfscCode(ifscCode)) {

            throw new DuplicateResourceException("IFSC Code already exists.");
        }

        // Check Email
        if (branchRepository.existsByEmail(request.getEmail())) {

            throw new DuplicateResourceException("Email already exists.");
        }

        // Check Phone Number
        if (branchRepository.existsByPhoneNumber(request.getPhoneNumber())) {

            throw new DuplicateResourceException("Phone Number already exists.");
        }

        // Map Request to Entity
        Branch branch = branchMapper.toEntity(request);

        branch.setIfscCode(ifscCode);
        branch.setActive(true);

        // Save Branch
        branch = branchRepository.save(branch);

        // Generate Branch Code
        String branchCode = String.format("BR-%04d", branch.getId());

        branch.setBranchCode(branchCode);

        // Update Branch
        branch = branchRepository.save(branch);

        log.info("Branch registered successfully with id : {}", branch.getId());

        // Return Branch Response
        return branchMapper.toResponse(branch);
    }

    // Update Branch
    @Override
    public BranchResponse updateBranch(Long id, UpdateBranchRequest request) {

        log.info("Updating branch with id : {}", id);

        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Branch not found with id : " + id));

        // Check IFSC Code
        if (!branch.getIfscCode().equalsIgnoreCase(request.getIfscCode())
                && branchRepository.existsByIfscCode(request.getIfscCode())) {

            throw new DuplicateResourceException("IFSC Code already exists.");
        }

        // Check Email
        if (!branch.getEmail().equalsIgnoreCase(request.getEmail())
                && branchRepository.existsByEmail(request.getEmail())) {

            throw new DuplicateResourceException("Email already exists.");
        }

        // Check Phone Number
        if (!branch.getPhoneNumber().equals(request.getPhoneNumber())
                && branchRepository.existsByPhoneNumber(request.getPhoneNumber())) {

            throw new DuplicateResourceException("Phone Number already exists.");
        }

        // Update Branch Details
        branch.setBranchName(request.getBranchName());
        branch.setIfscCode(request.getIfscCode().trim().toUpperCase());
        branch.setEmail(request.getEmail());
        branch.setPhoneNumber(request.getPhoneNumber());
        branch.setManagerName(request.getManagerName());

        branch.setAddressLine1(request.getAddressLine1());
        branch.setAddressLine2(request.getAddressLine2());
        branch.setCity(request.getCity());
        branch.setState(request.getState());
        branch.setCountry(request.getCountry());
        branch.setPinCode(request.getPinCode());

        branch = branchRepository.save(branch);

        log.info("Branch updated successfully with id : {}", id);

        return branchMapper.toResponse(branch);
    }

    // Get Branch By ID
    @Override
    @Transactional(readOnly = true)
    public BranchResponse getBranchById(Long id) {

        log.info("Fetching branch with id : {}", id);

        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Branch not found with id : " + id));

        return branchMapper.toResponse(branch);
    }

    // Get All Branches
    @Override
    @Transactional(readOnly = true)
    public List<BranchResponse> getAllBranches() {

        log.info("Fetching all branches");

        return branchRepository.findAll()
                .stream()
                .map(branchMapper::toResponse)
                .collect(Collectors.toList());
    }

    // Delete Branch (Soft Delete)
    @Override
    public ApiResponse deleteBranch(Long id) {

        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Branch not found with id : " + id));

        branch.setActive(false);

        branchRepository.save(branch);

        log.info("Branch soft deleted with id : {}", id);

        return ApiResponse.builder()
                .status(200)
                .message("Branch deleted successfully.")
                .timestamp(LocalDateTime.now())
                .build();
    }

    // Activate Branch
    @Override
    public ApiResponse activateBranch(Long id) {

        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Branch not found with id : " + id));

        branch.setActive(true);

        branchRepository.save(branch);

        log.info("Branch activated with id : {}", id);

        return ApiResponse.builder()
                .status(200)
                .message("Branch activated successfully.")
                .timestamp(LocalDateTime.now())
                .build();
    }

    // Deactivate Branch
    @Override
    public ApiResponse deactivateBranch(Long id) {

        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Branch not found with id : " + id));

        branch.setActive(false);

        branchRepository.save(branch);

        log.info("Branch deactivated with id : {}", id);

        return ApiResponse.builder()
                .status(200)
                .message("Branch deactivated successfully.")
                .timestamp(LocalDateTime.now())
                .build();
    }


}
