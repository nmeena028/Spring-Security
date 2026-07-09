package com.example.security.Controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("protected/api")
@CrossOrigin("*")
public class HomeController {


    @GetMapping("movies")
    public ResponseEntity<String[]>  getMovies(){
        String[] movies={"Inception",
                "Interstellar",
                "The Dark Knight"};
        System.out.println(movies);
        return ResponseEntity.status(HttpStatus.OK).body(movies);
    }

}
