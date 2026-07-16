package com.example.security.Controller;

import com.example.security.Dto.LoginRequest;
import com.example.security.Dto.RefreshTokenRequest;
import com.example.security.Dto.RegisterDto;
import com.example.security.Entity.User;
import com.example.security.Service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private final AuthService authService;

    @PostMapping("register")
    public ResponseEntity<String> register(@RequestBody RegisterDto registerUser){
        return ResponseEntity.status(HttpStatus.OK).body(authService.registerLogin(registerUser));
    }

        @GetMapping("/home")
        public String home(){

            return "Google Login Success";
        }

    @PostMapping("/login")
    public ResponseEntity<?> login( @RequestBody LoginRequest request){
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody RefreshTokenRequest request){
        return ResponseEntity.ok(authService.refreshToken(request));
    }
}
