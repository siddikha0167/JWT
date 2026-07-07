package com.example.jwt.services;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.jwt.dto.AuthenticationResponse;
import com.example.jwt.entity.user;
import com.example.jwt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.var;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtServices jwtServices;
    private final AuthenticationManager authenticationManager;

    public AuthenticationResponse register(AuthenticationResponse request)
    {
        var userObj =user.builder()
        .name(request.getName())
        .email(request.getEmail())
        .password(passwordEncoder.encode(request.getPassword()))
        .role(request.getRole())
        .build();
        userRepository.save(userObj);
        var jwtToken = jwtServices.generateToken(userObj);
        return AuthenticationResponse.builder()
        .token(jwtToken)
        .build();
    }
    public AuthenticationResponse authenticate (AuthenticationResponse request)
    {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
            request.getEmail(),
            request.getPassword()
            )
        );
        var userObj=userRepository.findByEmail(request.getEmail())
        .orElseThrow();
        var jwtToken=jwtServices.generateToken(userObj);
        return AuthenticationResponse.builder()
        .token(jwtToken)
        .build();
    }
}