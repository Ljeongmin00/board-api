package com.example.board.controller;

import com.example.board.dto.ApiResponse;
import com.example.board.dto.CommentCreateRequest;
import com.example.board.dto.CommentResponse;
import com.example.board.service.CommentService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/posts/{postId}/comments")
    public ApiResponse<CommentResponse> createComment(@PathVariable Long postId,@RequestBody CommentCreateRequest request){
        CommentResponse response = commentService.createComment(postId, request);

        return ApiResponse.success("댓글 생성 성공",response);
    }

    @GetMapping("/posts/{postId}/comments")
    public ApiResponse<List<CommentResponse>> getComments(@PathVariable Long postId){
        List<CommentResponse> response = commentService.getComments(postId);

        return ApiResponse.success("댓글 목록 조회 성공",response);
    }
}
