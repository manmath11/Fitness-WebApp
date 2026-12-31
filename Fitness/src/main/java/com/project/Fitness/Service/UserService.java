package com.project.Fitness.Service;

import com.project.Fitness.Repository.UserRepository;
import com.project.Fitness.dto.RegisterRequest;
import com.project.Fitness.dto.UserResponse;
import com.project.Fitness.model.User;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public UserResponse register(RegisterRequest request) {
        User user = User.builder()     //here used builder pattern to make application code simple
                .email(request.getEmail())
                .firstName(request.getFirstName())
                .password(request.getPassword())
                .lastName(request.getLastName())
                .build();
//            null,request.getEmail(),
//            request.getPassword(),
//            request.getFirstName(),
//            request.getLastName(),
//                null,
//                Instant.parse("2025-12-08T14:49:41.208Z")
//                                .atZone(ZoneOffset.UTC).toLocalDateTime(),
//                List.of(),
//                List.of()

        User savedUser = userRepository.save(user);
    return mapToResponse(savedUser);

    }

    private UserResponse mapToResponse(User savedUser) {
        UserResponse response = new UserResponse();
        response.setId(savedUser.getId());
        response.setEmail(savedUser.getEmail());
        response.setPassword(savedUser.getPassword());
        response.setFirstName(savedUser.getFirstName());
        response.setLastName(savedUser.getLastName());
        response.setCreatedAt(savedUser.getCreatedAt());
        response.setUpdatedAt(savedUser.getUpdatedAt());
        return response;
    }
}
