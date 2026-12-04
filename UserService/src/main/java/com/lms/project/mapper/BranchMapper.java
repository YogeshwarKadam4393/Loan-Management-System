package com.lms.project.mapper;

import org.mapstruct.Mapper;

import com.lms.project.dto.request.CreateBranchRequest;
import com.lms.project.dto.request.UpdateBranchRequest;
import com.lms.project.dto.response.BranchResponse;
import com.lms.project.entity.Branch;

@Mapper(componentModel = "spring")
public interface BranchMapper {

    Branch toEntity(CreateBranchRequest request);

    Branch toEntity(UpdateBranchRequest request);

    BranchResponse toResponse(Branch branch);

}
