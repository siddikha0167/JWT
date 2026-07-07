package com.example.jwt.dto;

import com.example.jwt.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationResponse 
{
    private String name;
    private String email;
    private String password;
    private Role role;    
}