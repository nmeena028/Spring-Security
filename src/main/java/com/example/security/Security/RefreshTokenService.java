package com.example.security.Security;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service

public class RefreshTokenService {


    public String generateRefreshToken(){

        return UUID.randomUUID().toString();

    }

}
