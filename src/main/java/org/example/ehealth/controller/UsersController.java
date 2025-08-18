package org.example.ehealth.controller;

import com.nimbusds.jose.JOSEException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ehealth.component.JwtUtils;
import org.example.ehealth.dto.request.RefreshRequest;
import org.example.ehealth.dto.request.UserRequest;
import org.example.ehealth.dto.response.ApiResponse;
import org.example.ehealth.dto.response.TokenResponse;
import org.example.ehealth.dto.response.UserResponse;
import org.example.ehealth.service.UsersService;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Slf4j
public class UsersController {
    private final UsersService usersService;
    private final JwtUtils jwtUtils;

    @PostMapping("/login")
    public ApiResponse<TokenResponse> login(@RequestBody UserRequest request) {
        return ApiResponse.<TokenResponse>builder()
                .data(usersService.loginUser(request))
                .build();
    }
//    @PostMapping("/register")
//    public ApiResponse<UserResponse> register(@RequestBody UserRequest request) {
//        return ApiResponse.<UserResponse>builder()
//                .data(usersService.creatUsers(request))
//                .build();
//    }
//    @PutMapping("/update")
//    public ApiResponse<UserResponse> update(@RequestHeader ("Authorization") String token, @RequestBody UserRequest request) throws ParseException {
//        return ApiResponse.<UserResponse>builder()
//                .data(usersService.updateUsers(token,request))
//                .build();
//    }
    @PostMapping("/refresh")
    public ApiResponse<TokenResponse> refresh(@RequestBody RefreshRequest request) throws ParseException, JOSEException {
        return ApiResponse.<TokenResponse>builder()
                .data(jwtUtils.refreshToken(request)).build();
    }

}
