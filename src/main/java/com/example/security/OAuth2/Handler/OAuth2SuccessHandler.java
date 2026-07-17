package com.example.security.OAuth2.Handler;

import com.example.security.Security.JwtUtil;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {


    private final JwtUtil jwtUtil;


    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication
    ) throws IOException, ServletException {


        System.out.println("===== OAuth Success Handler =====");


        OAuth2User oauth2User =
                (OAuth2User) authentication.getPrincipal();


        String email = oauth2User.getAttribute("email");


        // GitHub email null handling
        if(email == null){

            String login =
                    oauth2User.getAttribute("login");

            email = login + "@github.local";
        }


        System.out.println(
                "Generating JWT for : " + email
        );


        String token =
                jwtUtil.generateToken(email);


        response.setContentType("application/json");


        response.getWriter()
                .write(
                        """
                        {
                          "message":"OAuth2 Login Successful",
                          "email":"%s",
                          "token":"%s"
                        }
                        """
                                .formatted(email, token)
                );

    }
}