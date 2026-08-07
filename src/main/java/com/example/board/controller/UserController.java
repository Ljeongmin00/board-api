package com.example.board.controller;

import com.example.board.dto.*;
import com.example.board.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.board.dto.ApiResponse;

@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/users")
    public ApiResponse<UserResponse> createUser(@RequestBody UserCreateRequest request){
        UserResponse response = userService.createUser(request);

        return ApiResponse.success("회원가입이 완료되었습니다.",response);
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@RequestBody LoginRequest request){
        LoginResponse response = userService.login(request);

        return ApiResponse.success("로그인에 성공했습니다.",response);
    }
}
