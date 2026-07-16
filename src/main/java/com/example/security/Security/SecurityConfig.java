package com.example.security.Security;

import org.springframework.security.oauth2.core.user.OAuth2User;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {


    private final JwtAuthenticationFilter jwtAuthenticationFilter;


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {


        return http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll()
                        // OAuth2 URLs
                        .requestMatchers("/oauth2/**", "/login/**").permitAll()
                        .requestMatchers("/protected/public").permitAll()
                        .requestMatchers("/protected/admin").hasRole("ADMIN")
                        .requestMatchers("/protected/user").hasAnyRole("USER","ADMIN")
                        .requestMatchers("/protected/movies").authenticated()
                        .anyRequest().authenticated()
//                        .oauth2Login()
                )
                .oauth2Login(oauth2 -> oauth2
                .successHandler((request, response, authentication) -> {

                    OAuth2User user = (OAuth2User) authentication.getPrincipal();

                    System.out.println("Google Login Successful");
                    System.out.println("Name : " + user.getAttribute("name"));
                    System.out.println("Email : " + user.getAttribute("email"));

                    response.sendRedirect("/home");
                })
        )


                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                ).build();
    }
}