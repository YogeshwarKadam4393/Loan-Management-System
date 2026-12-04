package com.lms.project.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lms.project.dto.request.ChangePasswordRequest;
import com.lms.project.dto.request.LoginRequest;
import com.lms.project.dto.request.UpdateUserRequest;
import com.lms.project.dto.request.UserRegistrationRequest;
import com.lms.project.dto.response.ApiResponse;
import com.lms.project.dto.response.LoginResponse;
import com.lms.project.dto.response.UserResponse;
import com.lms.project.entity.Address;
import com.lms.project.entity.Branch;
import com.lms.project.entity.Role;
import com.lms.project.entity.User;
import com.lms.project.exception.BadRequestException;
import com.lms.project.exception.DuplicateResourceException;
import com.lms.project.exception.ResourceNotFoundException;
import com.lms.project.mapper.UserMapper;
import com.lms.project.repository.BranchRepository;
import com.lms.project.repository.RoleRepository;
import com.lms.project.repository.UserRepository;
import com.lms.project.service.UserService;
import com.lms.project.utils.CustomerCodeGenerator;
import com.lms.project.utils.Gender;
import com.lms.project.utils.RoleType;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BranchRepository branchRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final CustomerCodeGenerator customerCodeGenerator;


    // ================= REGISTER USER =================

    @Override
    public UserResponse registerUser(UserRegistrationRequest request) {

        // Check password match
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new BadRequestException("Password and confirm password do not match.");
        }

        // Check duplicate email
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists.");
        }

        // Check duplicate mobile number
        if (userRepository.existsByMobileNumber(request.getMobileNumber())) {
            throw new DuplicateResourceException("Mobile number already exists.");
        }

        // Check duplicate Aadhaar number
        if (userRepository.existsByAadhaarNumber(request.getAadhaarNumber())) {
            throw new DuplicateResourceException("Aadhaar number already exists.");
        }

        // Check duplicate PAN number
        if (userRepository.existsByPanNumber(request.getPanNumber())) {
            throw new DuplicateResourceException("PAN number already exists.");
        }

        // Find branch
        Branch branch = branchRepository.findById(request.getBranchId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Branch not found with ID: " + request.getBranchId()));

        if (!Boolean.TRUE.equals(branch.getActive())) {
            throw new BadRequestException("Selected branch is inactive.");
        }

        // Find CUSTOMER role
        Role role = roleRepository.findByRoleName(RoleType.CUSTOMER)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer role not found."));

        // Convert request into User entity
        User user = userMapper.toEntity(request);

        // Encode password
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Set branch
        user.setBranch(branch);

        // Set user status
        user.setActive(true);
        user.setAccountLocked(false);
        user.setFailedLoginAttempts(0);
        user.setLastLogin(null);

        // Set timestamps
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        // Assign role
        user.getRoles().add(role);

        // Create address
        Address address = Address.builder()
                .addressLine1(request.getAddressLine1())
                .addressLine2(request.getAddressLine2())
                .landmark(request.getLandmark())
                .city(request.getCity())
                .state(request.getState())
                .country(request.getCountry())
                .pinCode(request.getPinCode())
                .active(true)
                .build();

        address.setUser(user);
        user.setAddress(address);

        // Save user first time to generate ID
        User savedUser = userRepository.save(user);

        // Generate customer code using user ID
        String customerCode = customerCodeGenerator.generateCustomerCode(savedUser.getId());

        savedUser.setCustomerCode(customerCode);

        // Save user second time
        User finalUser = userRepository.save(savedUser);

        log.info("User registered successfully with ID: {}", finalUser.getId());

        return userMapper.toResponse(finalUser);
    }


    // ================= LOGIN USER =================

    @Override
    public LoginResponse login(LoginRequest request) {

        // Login implementation will be added later.

        return null;
    }


    // ================= GET USER BY ID =================

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with ID: " + id));

        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new ResourceNotFoundException("User is inactive.");
        }

        return userMapper.toResponse(user);
    }


    // ================= GET ALL USERS =================

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {

        List<User> users = userRepository.findAll();

        return users.stream()
                .filter(user -> Boolean.TRUE.equals(user.getActive()))
                .map(user -> userMapper.toResponse(user))
                .collect(Collectors.toList());
    }


    // ================= UPDATE USER =================

    @Override
    public UserResponse updateUser(Long id, UpdateUserRequest request) {

        // Find existing user
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with ID: " + id));

        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new BadRequestException("User is inactive.");
        }

        // Check duplicate email
        User existingEmail = userRepository.findByEmail(request.getEmail()).orElse(null);

        if (existingEmail != null && existingEmail.getId() != id.longValue()) {
            throw new DuplicateResourceException("Email already exists.");
        }

        // Check duplicate mobile number
        User existingMobile = userRepository.findByMobileNumber(request.getMobileNumber()).orElse(null);

        if (existingMobile != null && existingMobile.getId() != id.longValue()) {
            throw new DuplicateResourceException("Mobile number already exists.");
        }

        // Find branch
        Branch branch = branchRepository.findById(request.getBranchId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Branch not found with ID: " + request.getBranchId()));

        if (!Boolean.TRUE.equals(branch.getActive())) {
            throw new BadRequestException("Selected branch is inactive.");
        }

        // Update user details
        user.setFirstName(request.getFirstName());
        user.setMiddleName(request.getMiddleName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setMobileNumber(request.getMobileNumber());

        // LocalDate to String conversion
        user.setDateOfBirth(request.getDateOfBirth().toString());

        user.setGender(getGender(request.getGender()));
        user.setBranch(branch);

        // Get existing address
        Address address = user.getAddress();

        if (address == null) {
            address = new Address();
        }

        // Update address details
        address.setAddressLine1(request.getAddressLine1());
        address.setAddressLine2(request.getAddressLine2());
        address.setLandmark(request.getLandmark());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setCountry(request.getCountry());
        address.setPinCode(request.getPinCode());

        // Maintain relationship
        address.setUser(user);
        user.setAddress(address);

        user.setUpdatedAt(LocalDateTime.now());

        // Save updated user
        User updatedUser = userRepository.save(user);

        log.info("User updated successfully with ID: {}", id);

        return userMapper.toResponse(updatedUser);
    }


    // ================= DELETE USER =================

    @Override
    public ApiResponse deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with ID: " + id));

        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new BadRequestException("User is already inactive.");
        }

        // Soft delete
        user.setActive(false);
        user.setUpdatedAt(LocalDateTime.now());

        userRepository.save(user);

        log.info("User deleted successfully with ID: {}", id);

        return ApiResponse.builder()
                .status(200)
                .message("User deleted successfully.")
                .timestamp(LocalDateTime.now())
                .build();
    }


    // ================= CHANGE PASSWORD =================

    @Override
    public ApiResponse changePassword(Long id, ChangePasswordRequest request) {

        // Change password implementation will be added later.

        return null;
    }


    // ================= GET GENDER =================

    private Gender getGender(String gender) {

        if (gender == null || gender.trim().isEmpty()) {
            throw new BadRequestException("Gender is required.");
        }

        try {
            return Gender.valueOf(gender.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new BadRequestException("Invalid gender value.");
        }
    }

}
