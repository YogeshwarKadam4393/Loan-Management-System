package com.lms.project.service;

import java.util.List;

import com.lms.project.dto.request.ChangePasswordRequest;
import com.lms.project.dto.request.LoginRequest;
import com.lms.project.dto.request.UpdateUserRequest;
import com.lms.project.dto.request.UserRegistrationRequest;
import com.lms.project.dto.response.ApiResponse;
import com.lms.project.dto.response.LoginResponse;
import com.lms.project.dto.response.UserResponse;

public interface UserService {

	UserResponse registerUser(UserRegistrationRequest request);

	LoginResponse login(LoginRequest request);

	UserResponse getUserById(Long id);

	List<UserResponse> getAllUsers();

	UserResponse updateUser(Long id, UpdateUserRequest request);

	ApiResponse deleteUser(Long id);

	ApiResponse changePassword(Long id, ChangePasswordRequest request);

}
