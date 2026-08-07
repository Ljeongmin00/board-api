package com.example.board.dto;

public class UserCreateRequest {
    private String email;
    private String password;
    private String username;

    public UserCreateRequest(){
    }

    public String getEmail(){
        return email;
    }
    public String getPassword(){
        return password;
    }
    public String getUsername(){
        return username;
    }

    public void setEmail(String email){
        this.email = email;
    }
    public void setPassword(String password){
        this.password = password;
    }
    public void setUsername(String username){
        this.username = username;
    }

    public void validate() {
        if(email == null || email.isBlank()){
            throw new IllegalArgumentException("이메일은 필수입니다.");
        }
        if(password == null || password.isBlank()){
            throw new IllegalArgumentException("비밀번호는 필수입니다.");
        }
        if(username == null || username.isBlank()){
            throw new IllegalArgumentException("이름은 필수입니다.");
        }
        if(username.length() < 2 || username.length() > 20){
            throw new IllegalArgumentException("이름은 2자 이상 20자 이하이어야 합니다.");
        }
        if(!email.contains("@")){
            throw new IllegalArgumentException("이메일 형식이 올바르지 않습니다.");
        }
        if(password.length() < 8){
            throw new IllegalArgumentException("비밀번호는 8자 이상이어야 합니다.");
        }
    }

}
