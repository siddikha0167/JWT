package com.example.jwt.security;

import java.io.IOException;

import org.apache.tomcat.util.http.parser.Authorization;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.jwt.services.JwtServices;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthentication extends OncePerRequestFilter
{
    private final JwtServices jwtServices;
    private final UserDetailsService userDetailsService;
    
    @Override
    public void doFilterInternal(
        @NonNull HttpServletRequest request,
        @NonNull HttpServletResponse response,
        @NonNull FilterChain filterChain
    )
    throws ServletException , IOException
    {
        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String UserEmail;
        if(authHeader==null || authHeader.startsWith("Bearer"))
        {
            filterChain.doFilter(request, response);
            return;
        }
        jwt=authHeader.substring(7);
        userEmail = jwtServices.extractUsername(jwt);
        if(userEmail!=null && SecurityContextHolder.getContext().getAuthentication())
        {
            UserDetails userDetails =this.userDetailsService.loadUserByUsername(UserEmail);
            if(jwtServices.isTokenValid(jwt, userDetails))
            {
              UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
                
            }
        }
    }
}