package com.lms.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lms.project.entity.Branch;

@Repository
public interface BranchRepository extends JpaRepository<Branch, Long> {

    boolean existsByBranchCode(String branchCode);

    boolean existsByIfscCode(String ifscCode);

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);

    boolean existsByBranchNameIgnoreCaseAndCityIgnoreCase(
            String branchName, String city);

    Optional<Branch> findByBranchCode(String branchCode);

}
