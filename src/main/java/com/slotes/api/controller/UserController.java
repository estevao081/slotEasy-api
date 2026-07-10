package com.slotes.api.controller;

import com.slotes.api.dto.ProductDTOs;
import com.slotes.api.dto.UserDTOs;
import com.slotes.api.dto.UserDTOs.UserCreateRequest;
import com.slotes.api.dto.UserDTOs.UserResponse;
import com.slotes.api.dto.UserDTOs.UserUpdateRequest;
import com.slotes.api.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/users")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Usuários (Admin)", description = "Gerenciamento de usuários pelo administrador")
public class UserController {

    private final UserService userService;

    @PostMapping
    @Operation(summary = "Cadastrar novo usuário")
    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(request));
    }

    @GetMapping
    @Operation(summary = "Listar todos os usuários")
    public ResponseEntity<List<UserResponse>> findAll() {
        return ResponseEntity.ok(userService.listAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar usuário por ID")
    public ResponseEntity<UserResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.findById(id));
    }

    @GetMapping("/drt/{drt}")
    @Operation(summary = "Buscar colaborador por DRT")
    public ResponseEntity<UserDTOs.UserResponse> findByDrt(@PathVariable String drt) {
        return ResponseEntity.ok(userService.findByDrt(drt));
    }

    @GetMapping("/name/{name}")
    @Operation(summary = "Buscar colaboradores por nome")
    public ResponseEntity<List<UserDTOs.UserResponse>> findByName(@PathVariable String name) {
        return ResponseEntity.ok(userService.findByName(name));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar usuário")
    public ResponseEntity<UserResponse> update(@PathVariable Long id, @Valid @RequestBody UserUpdateRequest request) {
        return ResponseEntity.ok(userService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir usuário")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
