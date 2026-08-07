package com.example.board.service;

import com.example.board.domain.User;
import com.example.board.dto.UserResponse;
import com.example.board.dto.UserCreateRequest;
import com.example.board.repository.UserRepository;
import com.example.board.dto.LoginRequest;
import com.example.board.dto.LoginResponse;
import org.springframework.security.crypto.password.PasswordEncoder;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse createUser(UserCreateRequest request){
        request.validate();
        validateDuplicateEmail(request.getEmail());

        String encodedPassword = passwordEncoder.encode(request.getPassword());

        User user = new User(
                request.getUsername(),
                request.getEmail(),
                encodedPassword
        );
        User savedUser = userRepository.save(user);

        return UserResponse.from(savedUser);
    }

    @Transactional
    public LoginResponse login(LoginRequest request){
        request.validate();

        User user = getUserByEmailOrThrow(request.getEmail());
        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new IllegalArgumentException("이메일 또는 비밀번호가 올바르지 않습니다.");
        }
        return new LoginResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                "로그인 성공"
        );
    }

    private User getUserByEmailOrThrow(String email){
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("이메일 또는 비밀번호가 올바르지 않습니다."));
    }

    private void validateDuplicateEmail(String email){
        if(userRepository.existsByEmail(email)){
            throw new IllegalArgumentException("이미 사용 중인 이메일입니다.");
        }
    }

}
