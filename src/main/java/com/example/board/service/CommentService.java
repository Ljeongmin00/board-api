package com.example.board.service;

import com.example.board.domain.Comment;
import com.example.board.domain.Post;
import com.example.board.domain.User;
import com.example.board.dto.CommentResponse;
import com.example.board.dto.CommentCreateRequest;
import com.example.board.exception.PostNotFoundException;
import com.example.board.exception.UserNotFoundException;
import com.example.board.repository.CommentRepository;
import com.example.board.repository.PostRepository;
import com.example.board.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public CommentService(CommentRepository commentRepository,PostRepository postRepository, UserRepository userRepository){
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public CommentResponse createComment(Long postId, CommentCreateRequest request){
        request.validate();

        Post post = getPostorThrow(postId);
        User user = getUserOrThrow(request.getUserId());
        Comment comment = new Comment(
                request.getContent(),
                post,
                user
        );
        Comment savedComment = commentRepository.save(comment);
        return CommentResponse.from(savedComment);
    }

    @Transactional(readOnly = true)
    public List<CommentResponse> getComments(Long postId){
        if(!postRepository.existsById(postId)){
            throw new PostNotFoundException(postId);
        }
        return commentRepository.findByPostId(postId)
                .stream()
                .map(CommentResponse::from)
                .toList();
    }

    private Post getPostorThrow(Long postId){
        return postRepository.findById(postId)
                .orElseThrow(() -> new PostNotFoundException(postId));
    }

    private User getUserOrThrow(Long userId){
        return userRepository.findById(userId)
                .orElseThrow(() -> new PostNotFoundException(userId));
    }
}
