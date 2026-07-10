package com.example.security.Service;

import com.example.security.Dto.LoginRequest;
import com.example.security.Dto.LoginResponse;
import com.example.security.Dto.RefreshTokenRequest;
import com.example.security.Dto.RegisterDto;
import com.example.security.Entity.ROLES;
import com.example.security.Entity.User;
import com.example.security.Exception.UserNotFoundException;
import com.example.security.Repository.UserRepo;
import com.example.security.Security.JwtUtil;
import com.example.security.Security.RefreshTokenService;

import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {

    private final UserRepo userRepo;

    private final PasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;

    private final RefreshTokenService refreshTokenService;


    //Register method using RegisterDto
    public  String registerLogin(RegisterDto registerUser) {
        User user=new User();

        user.setName(registerUser.getName());
        user.setEmail(registerUser.getEmail());
        user.setPassword(passwordEncoder.encode(registerUser.getPassword()));
        user.setRole(ROLES.USER);

        userRepo.save(user);

        return "User register Successfully";
    }

    public LoginResponse login(LoginRequest loginRequest) {
         User user = userRepo.findByEmail(loginRequest.getEmail()).orElseThrow(()-> new UserNotFoundException("User Not Found"));

         if(!passwordEncoder.matches(loginRequest.getPassword(),user.getPassword())){
             throw new RuntimeException("Invalid Password");
         }
        String accessToken =
                jwtUtil.generateToken(user.getEmail());


        String refreshToken =
                refreshTokenService.generateRefreshToken();


        user.setRefreshToken(refreshToken);

        userRepo.save(user);


        return new LoginResponse(
                accessToken,
                refreshToken
        );
    }

    public String refreshToken(RefreshTokenRequest request){

        User user = userRepo.findByRefreshToken(request.getRefreshToken())
                .orElseThrow(
                        () -> new RuntimeException("Invalid Refresh Token")
                );


        return jwtUtil.generateToken(user.getEmail());

    }

}
