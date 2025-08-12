package com.example.demo.service;

import com.example.demo.Entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class CustomUserDetails implements UserDetails {

    private final User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Assuming you have a 'role' field in your User entity
        return Collections.singleton(new SimpleGrantedAuthority(user.getRole()));
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername(); // or user.getEmail() if email is used as username
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // Change based on your logic
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // Change based on your logic
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // Change based on your logic
    }

    @Override
    public boolean isEnabled() {
        return true; // Change based on your logic
    }

    public User getUser() {
        return user;
    }
}
