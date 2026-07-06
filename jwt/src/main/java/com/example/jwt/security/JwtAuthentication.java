package com.example.jwt.security;

import java.io.IOException;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.example.jwt.services.JwtServices;

import io.micrometer.common.lang.NonNull;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor

public class JwtAuthentication extends OncePerRequestFilter {
    private final JwtServices jwtServices;
    private final UserDetailsService userDetailsService;
    @Override
    public void doFilterInternal(
        @NonNull HttpServletRequest request,
        @NonNull HttpServletResponse response,
        @NonNull FilterChain filterChain
    )throws ServletException,IOException{
        final String authHeader=request.getHeader("Authorization");
        final String jwt;
        final String UserEmail;
        if(authHeader==null || authHeader.startsWith("Bearer")){
            filterChain.doFilter(request, response);
            return;
        }
        jwt=authHeader.substring(7);
        userEmail = jwtServices.extractUsername(jwt);
        if(userEmail!=null && SecurityContextHolder.getContext().getAuthentication()){
            UserDetails userdetails=this.userDetailsService.loadUserByUsername(UserEmail);
            if(jwtServices.isTokenValid(UserEmail, null)){
                bbmn
            }
        }
    }
}
