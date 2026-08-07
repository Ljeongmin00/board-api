package com.example.board.service;

import com.example.board.dto.PostCreateRequest;
import com.example.board.dto.PostResponse;
import com.example.board.dto.UserCreateRequest;
import com.example.board.dto.UserResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class PostServiceTest {

    @Autowired
    private UserService userService;

    @Autowired
    private PostService postService;

    @Test
    public void 게시물_작성_성공(){
        UserCreateRequest userRequest = new UserCreateRequest();
        userRequest.setUsername("writer");
        userRequest.setEmail("writer51@example.com");
        userRequest.setPassword("password123");

        UserResponse user = userService.createUser(userRequest);

        PostCreateRequest postRequest = new PostCreateRequest();
        postRequest.setTitle("테스트 제목");
        postRequest.setContent("테스트 내용");
        postRequest.setUserId(user.getId());

        PostResponse response = postService.createPost(postRequest);

        assertThat(response.getId()).isNotNull();
        assertThat(response.getTitle()).isEqualTo("테스트 제목");
        assertThat(response.getContent()).isEqualTo("테스트 내용");
        assertThat(response.getUserId()).isEqualTo(user.getId());
        assertThat(response.getUsername()).isEqualTo("writer");
    }
}
