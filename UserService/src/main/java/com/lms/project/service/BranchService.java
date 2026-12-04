package com.lms.project.service;

import java.util.List;

import com.lms.project.dto.request.CreateBranchRequest;
import com.lms.project.dto.request.UpdateBranchRequest;
import com.lms.project.dto.response.ApiResponse;
import com.lms.project.dto.response.BranchResponse;

public interface BranchService {

    BranchResponse createBranch(CreateBranchRequest request);

    BranchResponse updateBranch(Long id, UpdateBranchRequest request);

    BranchResponse getBranchById(Long id);

    List<BranchResponse> getAllBranches();

    ApiResponse deleteBranch(Long id);

    ApiResponse activateBranch(Long id);

    ApiResponse deactivateBranch(Long id);

}
