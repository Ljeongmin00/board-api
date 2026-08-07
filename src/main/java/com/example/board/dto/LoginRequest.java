package com.example.board.dto;

public class LoginRequest {
    private String email;
    private String password;

    public LoginRequest(){
    }

    public LoginRequest(String email, String password){
        this.email = email;
        this.password = password;
    }

    public void validate(){
        if(email == null || email.isBlank()){
            throw new IllegalArgumentException("이메일은 필수입니다.");
        }
        if(!email.contains("@")){
            throw new IllegalArgumentException("이메일 형식이 올바르지 않습니다.");
        }
        if(password == null || password.isBlank()){
            throw new IllegalArgumentException("비밀번호는 필수입니다.");
        }
    }

    public String getEmail(){
        return email;
    }
    public String getPassword(){
        return password;
    }

}
