//package com.slotes.api.service;
//
//import com.slotes.api.dto.AuthDTOs.LoginRequest;
//import com.slotes.api.dto.AuthDTOs.LoginResponse;
//import com.slotes.api.model.User;
//import com.slotes.api.repository.UserRepository;
//import com.slotes.api.security.JwtService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class AuthService {
//
//    private final UserRepository userRepository;
//    //private final JwtService jwtService;
//    private final AuthenticationManager authenticationManager;
//
//    public LoginResponse login(LoginRequest request) {
//        authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(request.drt(), request.password())
//        );
//
//        User user = userRepository.findByDrt(request.drt())
//                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
//
//        //String token = jwtService.generateToken(user);
//        return new LoginResponse(token);
//    }
//}
