package com.example.board.exception;

public class PostNotFoundException extends RuntimeException{

    public PostNotFoundException(Long id){
        super("게시물을 찾을 수 없습니다. id=" + id);
    }
}
