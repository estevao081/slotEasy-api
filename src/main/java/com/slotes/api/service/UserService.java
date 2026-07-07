package com.slotes.api.service;

import com.slotes.api.dto.ProductDTOs;
import com.slotes.api.dto.UserDTOs;
import com.slotes.api.dto.UserDTOs.UserCreateRequest;
import com.slotes.api.dto.UserDTOs.UserResponse;
import com.slotes.api.dto.UserDTOs.UserUpdateRequest;
import com.slotes.api.exception.DuplicateResourceException;
import com.slotes.api.exception.InvalidDrtException;
import com.slotes.api.exception.InvalidNameException;
import com.slotes.api.exception.ResourceNotFoundException;
import com.slotes.api.mapper.UserMapper;
import com.slotes.api.model.Product;
import com.slotes.api.model.User;
import com.slotes.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserResponse create(UserCreateRequest request) {
        if (userRepository.existsByDrt(request.drt())) {
            throw new DuplicateResourceException("DRT já cadastrado: " + request.drt());
        }

        if(!request.name().matches("^[A-Za-zÀ-ÖØ-öø-ÿ]+(?: [A-Za-zÀ-ÖØ-öø-ÿ]+){1,2}$")) {
            throw new InvalidNameException("Informe nome e sobrenome");
        }

        if(!request.drt().matches("^\\d+$")) {
            throw new InvalidDrtException("DRT inválido");
        }

        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.password()));

        return userMapper.toResponse(userRepository.save(user));
    }

    public List<UserResponse> listAll() {
        return userRepository.findAll(Sort.by("createdAt").descending())
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    public UserResponse findById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Colaborador não encontrado"));
        return userMapper.toResponse(user);
    }

    public UserDTOs.UserResponse findByDrt(String drt) {
        User user = userRepository.findByDrt(drt)
                .orElseThrow(() -> new ResourceNotFoundException("Colaborador não encontrado"));
        return userMapper.toResponse(user);
    }

    public List<UserDTOs.UserResponse> findByName(String name) {
        return userRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    public UserResponse update(Long id, UserUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));

        if (userRepository.existsByDrtAndIdNot(request.drt(), id)) {
            throw new DuplicateResourceException("DRT já cadastrado: " + request.drt());
        }

        if(!request.name().matches("^[A-Za-zÀ-ÖØ-öø-ÿ]+(?: [A-Za-zÀ-ÖØ-öø-ÿ]+){1,2}$")) {
            throw new InvalidNameException("Informe nome e sobrenome");
        }

        if(!request.drt().matches("^\\d+$")) {
            throw new InvalidDrtException("DRT inválido");
        }

        user.setDrt(request.drt());
        user.setName(request.name());
        user.setRole(request.role());

        if (request.password() != null && !request.password().isBlank()) {
            user.setPassword(passwordEncoder.encode(request.password()));
        }

        return userMapper.toResponse(userRepository.save(user));
    }

    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuário não encontrado");
        }
        userRepository.deleteById(id);
    }
}
