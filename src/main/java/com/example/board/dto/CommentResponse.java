package com.example.board.dto;

import com.example.board.domain.Comment;

public class CommentResponse {

    private Long id;
    private String content;
    private Long postId;
    private Long userId;
    private String username;

    public CommentResponse(Long id, String content, Long postId, Long userId, String username){
        this.id = id;
        this.content = content;
        this.postId = postId;
        this.userId = userId;
        this.username = username;
    }

    public static CommentResponse from(Comment comment){
        return new CommentResponse(
                comment.getId(),
                comment.getContent(),
                comment.getPost().getId(),
                comment.getUser().getId(),
                comment.getUser().getUsername()
        );
    }
    public Long getId(){
        return id;
    }
    public String getContent(){
        return content;
    }
    public Long getPostId(){
        return postId;
    }
    public Long getUserId(){
        return userId;
    }
    public String getUsername(){
        return username;
    }
}
