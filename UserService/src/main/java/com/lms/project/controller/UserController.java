package com.lms.project.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lms.project.dto.request.ChangePasswordRequest;
import com.lms.project.dto.request.LoginRequest;
import com.lms.project.dto.request.UpdateUserRequest;
import com.lms.project.dto.request.UserRegistrationRequest;
import com.lms.project.dto.response.ApiResponse;
import com.lms.project.dto.response.LoginResponse;
import com.lms.project.dto.response.UserResponse;
import com.lms.project.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;


    // ================= REGISTER USER =================

    @PostMapping("/registerUser")
    public ResponseEntity<UserResponse> registerUser(
            @Valid @RequestBody UserRegistrationRequest request) {

        log.info("User registration request received");

        UserResponse response = userService.registerUser(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    // ================= LOGIN USER =================

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        log.info("User login request received");

        LoginResponse response = userService.login(request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= GET ALL USERS =================

    @GetMapping("/getAllUsers")
    public ResponseEntity<List<UserResponse>> getAllUsers() {

        log.info("Request received to fetch all users");

        List<UserResponse> response = userService.getAllUsers();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= GET USER BY ID =================

    @GetMapping("/getUserById/{id}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable Long id) {

        log.info("Request received to fetch user ID: {}", id);

        UserResponse response = userService.getUserById(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= UPDATE USER =================

    @PutMapping("/updateUser/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest request) {

        log.info("Request received to update user ID: {}", id);

        UserResponse response = userService.updateUser(id, request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= DELETE USER =================

    @DeleteMapping("/deleteUser/{id}")
    public ResponseEntity<ApiResponse> deleteUser(
            @PathVariable Long id) {

        log.info("Request received to delete user ID: {}", id);

        ApiResponse response = userService.deleteUser(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // ================= CHANGE PASSWORD =================

    @PutMapping("/changePassword/{id}")
    public ResponseEntity<ApiResponse> changePassword(
            @PathVariable Long id,
            @Valid @RequestBody ChangePasswordRequest request) {

        log.info("Request received to change password for user ID: {}", id);

        ApiResponse response = userService.changePassword(id, request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
