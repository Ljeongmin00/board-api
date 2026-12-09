package com.example.board.service;

import com.example.board.dto.PageResponse;
import com.example.board.dto.PostCreateRequest;
import com.example.board.dto.PostUpdateRequest;
import com.example.board.exception.PostNotFoundException;
import com.example.board.repository.PostRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.board.dto.PostResponse;
import com.example.board.domain.Post;
import org.springframework.transaction.annotation.Transactional;
import com.example.board.domain.User;
import com.example.board.repository.UserRepository;
import com.example.board.exception.UserNotFoundException;
import com.example.board.repository.CommentRepository;

import java.util.List;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final CommentRepository commentRepository;

    public PostService(PostRepository postRepository, UserRepository userRepository, CommentRepository commentRepository){
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.commentRepository = commentRepository;
    }

    @Transactional
    public PostResponse createPost(PostCreateRequest request){
        request.validate();

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new UserNotFoundException(request.getUserId()));
        Post post = new Post(
                request.getTitle(),
                request.getContent(),
                user
        );
        Post savedPost = postRepository.save(post);

        return PostResponse.from(savedPost);
    }

    @Transactional(readOnly = true)
    public PageResponse<PostResponse> getPosts(Pageable pageable){
        Page<PostResponse> posts = postRepository.findAll(pageable)
                .map(PostResponse::from);

        return PageResponse.from(posts);
    }

    @Transactional(readOnly = true)
    public PostResponse getPost(Long id){
        Post post = getPostOrThrow(id);

        return PostResponse.from(post);
    }

    @Transactional
    public PostResponse updatePost(Long id, PostUpdateRequest request) {
        request.validate();

        Post post = getPostOrThrow(id);

        post.update(request.getTitle(), request.getContent());

        Post savedPost = postRepository.save(post);

        return PostResponse.from(savedPost);
    }

    @Transactional
    public void deletePost(Long id){
        Post post = getPostOrThrow(id);

        commentRepository.deleteByPostId(id);
        commentRepository.flush();

        postRepository.delete(post);
    }

    @Transactional(readOnly = true)
    public PageResponse<PostResponse> searchPosts(String keyword, Pageable pageable){
        if(keyword == null || keyword.isBlank()){
            throw new IllegalArgumentException("검색어는 필수입니다.");
        }
        Page<PostResponse> posts = postRepository
                .findByTitleContainingOrContentContaining(keyword, keyword, pageable)
                .map(PostResponse::from);

        return PageResponse.from(posts);
    }

    private Post getPostOrThrow(Long id){
        return postRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException(id));
    }
}
