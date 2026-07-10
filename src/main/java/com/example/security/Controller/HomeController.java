package com.example.security.Controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/protected")
public class HomeController {


    @GetMapping("/movies")
    public ResponseEntity<String[]>  getMovies(){
        String[] movies={"Inception",
                "Interstellar",
                "The Dark Knight"};
        System.out.println(movies);
        return ResponseEntity.status(HttpStatus.OK).body(movies);
    }


    @GetMapping("/public")
    public String publicApi() {
        return "Public API";
    }

    @GetMapping("/user")
    public String userApi() {
        return "Welcome User";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String adminApi() {
        return "Welcome Admin";
    }

}
