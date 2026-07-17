package com.example.security.Security;

import com.example.security.OAuth2.Handler.GoogleOAuth2SuccessHandler;
import com.example.security.OAuth2.Service.GoogleOidcUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {


    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    private final GoogleOidcUserService googleOAuth2UserService;

    private final GoogleOAuth2SuccessHandler googleOAuth2SuccessHandler;


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {


        return http

                // Disable CSRF because we are using JWT
                .csrf(csrf -> csrf.disable())


                // Stateless session for JWT
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.IF_REQUIRED
                        )
                )


                .authorizeHttpRequests(auth -> auth

                        // Normal login APIs
                        .requestMatchers("/auth/**").permitAll()


                        // OAuth2 endpoints
                        .requestMatchers(
                                "/oauth2/**",
                                "/login/**"
                        ).permitAll()


                        // Public API
                        .requestMatchers("/protected/public")
                        .permitAll()


                        // Role based APIs
                        .requestMatchers("/protected/admin")
                        .hasRole("ADMIN")


                        .requestMatchers("/protected/user")
                        .hasAnyRole("USER", "ADMIN")


                        // Login required
                        .requestMatchers("/protected/movies")
                        .authenticated()


                        .anyRequest()
                        .authenticated()
                )


                // Google OAuth2 Login
//                .oauth2Login(oauth2 -> oauth2
//                        // Get user details from Google
//                        .userInfoEndpoint(userInfo ->
//                                userInfo.userService(customOAuth2UserService))
//                        // After successful Google login
//                        .successHandler(customOAuth2SuccessHandler))
                .oauth2Login(oauth2 -> oauth2

                        .userInfoEndpoint(userInfo ->

                                userInfo.oidcUserService(googleOAuth2UserService)

                        )

                        .successHandler(googleOAuth2SuccessHandler)

                )
                // JWT Filter
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                )


                .build();
    }
}