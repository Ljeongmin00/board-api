package com.example.board.dto;

public class CommentCreateRequest {

    private String content;
    private Long userId;

    public CommentCreateRequest(){
    }

    public String getContent(){
        return content;
    }
    public Long getUserId(){
        return userId;
    }

    public void setContent(String content){
        this.content = content;
    }
    public void setUserId(Long userId){
        this.userId = userId;
    }

    public void validate(){
        if(content == null || content.isBlank()){
            throw new IllegalArgumentException("댓글 내용은 필수입니다.");
        }
        if(content.length() > 1000){
            throw new IllegalArgumentException("댓글은 1000자 이하이어야 합니다.");
        }
        if(userId == null){
            throw new IllegalArgumentException("작성자 id는 필수입니다.");
        }
    }
}
