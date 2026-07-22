package com.slotes.api.dto;

import com.slotes.api.model.Role;
import jakarta.validation.constraints.NotBlank;

public class AuthDTOs {

    public record LoginRequest(
            @NotBlank(message = "DRT é obrigatório")
            String drt,

            @NotBlank(message = "Senha é obrigatória")
            String password
    ) {}

    public record LoginResponse(String token, String name, String drt, Role role) {}
}
