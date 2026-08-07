package com.example.board.dto;

import com.example.board.domain.User;

public class UserResponse {
    private Long id;
    private String email;
    private String username;

    public UserResponse(Long id, String email, String username){
        this.id = id;
        this.email = email;
        this.username = username;
    }

    public static UserResponse from(User user){
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getUsername()
        );
    }

    public Long getId(){
        return id;
    }
    public String getEmail(){
        return email;
    }
    public String getUsername(){
        return username;
    }
}
