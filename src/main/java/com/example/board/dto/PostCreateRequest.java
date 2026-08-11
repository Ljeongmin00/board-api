package com.example.board.dto;

public class PostCreateRequest {
    private String title;
    private String content;
    private Long userId;

    public PostCreateRequest(){
    }

    public String getTitle(){
        return title;
    }
    public String getContent(){
        return content;
    }
    public Long getUserId(){
        return userId;
    }

    public void setTitle(String title){
        this.title = title;
    }
    public void setContent(String content){
        this.content = content;
    }
    public void setUserId(Long userId){
        this.userId = userId;
    }

    public void validate() {
        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("제목은 필수입니다.");
        }
        if(title.length() > 100){
            throw new IllegalArgumentException("제목은 100자 이하이어야 합니다.");
        }
        if(content == null || content.isBlank()){
            throw new IllegalArgumentException("내용은 필수입니다.");
        }
        if(content.length() > 5000){
            throw new IllegalArgumentException("내용은 5000자 이하이어야 합니다.");
        }
        if(userId == null){
            throw new IllegalArgumentException("작성자 id는 필수입니다.");
        }
    }
}
