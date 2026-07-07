package com.slotes.api.dto;

import com.slotes.api.model.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UserDTOs {

    public record UserCreateRequest(
            @NotBlank(message = "DRT é obrigatório")
            String drt,

            @NotBlank(message = "Nome é obrigatório")
            String name,

            @NotBlank(message = "Senha é obrigatória")
            @Size(min = 6, message = "Senha deve ter no mínimo 6 caracteres")
            String password,

            @NotNull(message = "Role é obrigatória")
            Role role
    ) {}

    public record UserUpdateRequest(
            @NotBlank(message = "DRT é obrigatório")
            String drt,

            @NotBlank(message = "Nome é obrigatório")
            String name,

            @Size(min = 6, message = "Senha deve ter no mínimo 6 caracteres")
            String password,

            @NotNull(message = "Role é obrigatória")
            Role role
    ) {}

    public record UserResponse(
            Long id,
            String drt,
            String name,
            Role role
    ) {}
}
