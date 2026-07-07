package com.slotes.api.mapper;

import com.slotes.api.dto.UserDTOs.UserCreateRequest;
import com.slotes.api.dto.UserDTOs.UserResponse;
import com.slotes.api.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserCreateRequest request) {
        return User.builder()
                .drt(request.drt())
                .name(request.name())
                .role(request.role())
                .build();
    }

    public UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getDrt(), user.getName(), user.getRole());
    }
}
