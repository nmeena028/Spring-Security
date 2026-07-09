package com.example.security.Security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Function;

@Component
public class JwtUtil {

    // Secret Key
    private final String SECRET =
            "mySuperSgftghjhgtyudcm578968gfcdyhtf69589ghfthtn12345hju654698hf654yth678901hjg2345hgf67890";

    // Convert String Secret into SecretKey
    private SecretKey getSignKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    // Generate JWT Token
    public String generateToken(String email) {

        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(getSignKey())
                .compact();
    }

    // Extract Email from Token
    public String ExtractUsername(String token){
        return extractClaim(token,Claims::getSubject);
    }

    //Extract Expiration Time
    public Date ExtractExpireTime(String token){
        return extractClaim(token,Claims::getExpiration);
    }

    //Check token Expire or not
    public boolean isTokenExpire(String token){
        return ExtractExpireTime(token).before(new Date());
    }

    //Validate token
    public boolean ValidateToken(String token,String email){
        String userName=ExtractUsername(token);

        return userName.equals(email)&& isTokenExpire(token);
    }

    // Generic Method
    public <T> T extractClaim(String token,
                              Function<Claims, T> resolver) {

        Claims claims = Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return resolver.apply(claims);
    }

    
}