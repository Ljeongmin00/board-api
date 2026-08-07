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

        return ApiResponse.success("게시글이 작성되었습니다.",response);
    }

    @GetMapping("/posts")
    public ApiResponse<PageResponse<PostResponse>> getPosts(Pageable pageable){
        PageResponse<PostResponse> response = postService.getPosts(pageable);

        return ApiResponse.success(response);
    }

    @GetMapping("/posts/search")
    public ApiResponse<PageResponse<PostResponse>> searchPosts(@RequestParam String keyword, Pageable pageable){
        PageResponse<PostResponse> response = postService.searchPosts(keyword, pageable);

        return ApiResponse.success("게시글 검색이 완료되었습니다.",response);
    }

    @GetMapping("/posts/{id}")
    public ApiResponse<PostResponse> getPost(@PathVariable Long id){
        PostResponse response = postService.getPost(id);

        return ApiResponse.success(response);
    }

    @PutMapping("/posts/{id}")
    public ApiResponse<PostResponse> updatePost(@PathVariable Long id,@RequestBody PostUpdateRequest request){
        PostResponse response = postService.updatePost(id, request);

        return ApiResponse.success(response);
    }


    @DeleteMapping("/posts/{id}")
    public ApiResponse<Void> deletePost(@PathVariable Long id){
        postService.deletePost(id);

        return ApiResponse.success("게시글이 삭제되었습니다.", null);
    }

}
