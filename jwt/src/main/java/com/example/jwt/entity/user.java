package com.example.jwt.entity;
import jakarta.persistence.*;
import lombok.*;

import org.apache.catalina.Role;
import org.springframework.security.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
@Data
@Builder
@AllArgsConstructor
@Entity
@Table(name = "_user")
public class user implements UserDetails
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String Name;

    @Column(unique =  true, nullable = false)
    private String Email;

    @Column(nullable = false)
    private String Password;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities()
    {
        return List.of(new SimpleGrantedAuthority("ROLE_"+role.getName()));
    }

    @Override
    public String getUsername()
    {
        return Email;
    }
    @Override
    public boolean isAccountNotExpired()
    {
        return true;
    }
    @Override
    public boolean isAccountNotLocked()
    {
        return true;
    }
    @Override boolean isCredentialsNotExpired()
    {
        return true;
    }

    @Override
    public boolean isEnabled() 
    {
        return true;
    }
}