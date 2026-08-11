package com.example.board.controller;

import com.example.board.dto.*;
import com.example.board.service.PostService;

import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
public class PostController {
    private final PostService postService;

    public PostController(PostService postService){
        this.postService = postService;
    }

    @PostMapping("/posts")
    public ApiResponse<PostResponse> createPost(@RequestBody PostCreateRequest request){
        PostResponse response = postService.createPost(request);

        return ApiResponse.success("게시글 생성 성공",response);
    }

    @GetMapping("/posts")
    public ApiResponse<PageResponse<PostResponse>> getPosts(Pageable pageable){
        PageResponse<PostResponse> response = postService.getPosts(pageable);

        return ApiResponse.success("게시글 목록 조회 성공",response);
    }

    @GetMapping("/posts/search")
    public ApiResponse<PageResponse<PostResponse>> searchPosts(@RequestParam String keyword, Pageable pageable){
        PageResponse<PostResponse> response = postService.searchPosts(keyword, pageable);

        return ApiResponse.success("게시글 검색 성공",response);
    }

    @GetMapping("/posts/{id}")
    public ApiResponse<PostResponse> getPost(@PathVariable Long id){
        PostResponse response = postService.getPost(id);

        return ApiResponse.success("게시글 조회 성공",response);
    }

    @PutMapping("/posts/{id}")
    public ApiResponse<PostResponse> updatePost(@PathVariable Long id,@RequestBody PostUpdateRequest request){
        PostResponse response = postService.updatePost(id, request);

        return ApiResponse.success("게시글 수정 성공",response);
    }


    @DeleteMapping("/posts/{id}")
    public ApiResponse<Void> deletePost(@PathVariable Long id){
        postService.deletePost(id);

        return ApiResponse.success("게시글 삭제 성공", null);
    }

}
