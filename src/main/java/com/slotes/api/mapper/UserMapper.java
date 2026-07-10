package com.slotes.api.mapper;

import com.slotes.api.dto.UserDTOs.UserCreateRequest;
import com.slotes.api.dto.UserDTOs.UserResponse;
import com.slotes.api.exception.InvalidDrtException;
import com.slotes.api.exception.InvalidNameException;
import com.slotes.api.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserCreateRequest request) {

        if(!request.name().matches("^[A-Za-zÀ-ÖØ-öø-ÿ]+(?: [A-Za-zÀ-ÖØ-öø-ÿ]+){1,2}$")) {
            throw new InvalidNameException("Informe apenas nome e sobrenome");
        }

        if(!request.drt().matches("^\\d+$")) {
            throw new InvalidDrtException("DRT inválido");
        }

        return User.builder()
                .drt(request.drt())
                .name(request.name().trim())
                .role(request.role())
                .build();
    }

    public UserResponse toResponse(User user) {
        if(!user.getName().matches("^[A-Za-zÀ-ÖØ-öø-ÿ]+(?: [A-Za-zÀ-ÖØ-öø-ÿ]+){1,2}$")) {
            throw new InvalidNameException("Informe apenas nome e sobrenome");
        }

        if(!user.getDrt().matches("^\\d+$")) {
            throw new InvalidDrtException("DRT inválido");
        }
        return new UserResponse(user.getId(), user.getDrt(), user.getName().trim(), user.getRole());
    }
}
