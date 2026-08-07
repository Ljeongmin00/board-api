package com.example.board.service;

import com.example.board.dto.UserCreateRequest;
import com.example.board.dto.UserResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Transactional
public class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    public void 회원가입_성공(){
        UserCreateRequest request = new UserCreateRequest();
        request.setUsername("tester");
        request.setEmail("tester51@example.com");
        request.setPassword("password123");

        UserResponse response = userService.createUser(request);

        assertThat(response.getId()).isNotNull();
        assertThat(response.getUsername()).isEqualTo("tester");
        assertThat(response.getEmail()).isEqualTo("tester51@example.com");
    }

    @Test
    public void 중복_이메일이면_회원가입_실패(){
        UserCreateRequest request = new UserCreateRequest();
        request.setUsername("tester");
        request.setEmail("duplicate51@example.com");
        request.setPassword("password123");

        userService.createUser(request);

        UserCreateRequest duplicateRequest = new UserCreateRequest();
        duplicateRequest.setUsername("tester2");
        duplicateRequest.setEmail("duplicate51@example.com");
        duplicateRequest.setPassword("password123");

        assertThatThrownBy(() -> userService.createUser(duplicateRequest))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("이미 사용 중인 이메일입니다.");
    }
}
