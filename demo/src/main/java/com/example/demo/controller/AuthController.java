package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController

@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login") //login funct
    public ResponseEntity<?> login(@RequestBody User loginData) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(); // dodat by cript
        Optional<User> user = userRepository.findByUsername(loginData.getUsername());


        if (user.isPresent() && encoder.matches(loginData.getPassword(), user.get().getPassword())) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Error while login, try again");
        }
    }


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User newUser) {
        if (userRepository.findByUsername(newUser.getUsername()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Username is taken");
        }
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();  //dodat by cript za sifrovanje
        String hashedPassword = encoder.encode(newUser.getPassword());
        newUser.setPassword(hashedPassword);

        User savedUser = userRepository.save(newUser);
        return ResponseEntity.ok(savedUser);
    }

}

