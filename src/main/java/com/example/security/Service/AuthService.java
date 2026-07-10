package com.example.security.Service;

import com.example.security.Dto.LoginRequest;
import com.example.security.Dto.RegisterDto;
import com.example.security.Entity.ROLES;
import com.example.security.Entity.User;
import com.example.security.Repository.UserRepo;
import com.example.security.Security.JwtUtil;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {

    @Autowired
    private final UserRepo userRepo;

    @Autowired
    private final PasswordEncoder passwordEncoder;

    @Autowired
    private final JwtUtil jwtUtil;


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

    public String login(LoginRequest loginRequest) {
         User user = userRepo.findByEmail(loginRequest.getEmail()).orElseThrow(()-> new RuntimeException("User Not Found"));

         if(!passwordEncoder.matches(loginRequest.getPassword(),user.getPassword())){
             throw new RuntimeException("Invalid Password");
         }
         return jwtUtil.generateToken(user.getEmail());
    }

}
