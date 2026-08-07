package com.example.board.dto;
import com.example.board.domain.Post;

public class PostResponse {
    private Long id;
    private String title;
    private String content;
    private Long userId;
    private String username;

    public PostResponse(Long id, String title, String content, Long userId, String authorName){
        this.id = id;
        this.title = title;
        this.content = content;
        this.userId = userId;
        this.username = authorName;
    }

    public Long getId(){
        return id;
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
    public String getUsername(){
        return username;
    }

    public static PostResponse from(Post post) {
        return new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getUser().getId(),
                post.getUser().getUsername()
        );
    }
}
