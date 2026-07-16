package com.example.security.Service;

import com.example.security.Entity.User;
import com.example.security.Exception.UserNotFoundException;
import com.example.security.Repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepo repository;

    @Override
    public UserDetails loadUserByUsername(String username) {

        return repository.findByEmail(username)
                .orElseThrow(() ->
                        new UserNotFoundException("User Not Found"));
    }
}
