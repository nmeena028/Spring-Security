package com.example.security.OAuth2.Service;

import com.example.security.Entity.ROLES;
import com.example.security.Entity.User;
import com.example.security.Repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GithubOAuth2UserService extends DefaultOAuth2UserService {

    private final UserRepo userRepo;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {

        System.out.println("===== GitHub OAuth2UserService =====");

        OAuth2User oauth2User = super.loadUser(userRequest);

        String login = oauth2User.getAttribute("login");
        String name = oauth2User.getAttribute("name");
        String email = oauth2User.getAttribute("email");
        String avatar = oauth2User.getAttribute("avatar_url");

        // GitHub may return null email
        if (email == null) {
            email = login + "@github.local";
        }

        System.out.println("Login  : " + login);
        System.out.println("Name   : " + name);
        System.out.println("Email  : " + email);
        System.out.println("Avatar : " + avatar);

        final String finalEmail = email;
        final String finalName = (name != null) ? name : login;

        userRepo.findByEmail(finalEmail)
                .orElseGet(() -> {

                    System.out.println("Creating GitHub User...");

                    User user = new User();
                    user.setName(finalName);
                    user.setEmail(finalEmail);
                    user.setPassword(null);
                    user.setRole(ROLES.USER);

                    return userRepo.save(user);
                });

        return oauth2User;
    }
}
