package com.AuthenticationAndAuthorization.AuthenticationProject.controller;


import com.AuthenticationAndAuthorization.AuthenticationProject.exceptionhandler.UserNotFoundException;
import com.AuthenticationAndAuthorization.AuthenticationProject.model.Users;
import com.AuthenticationAndAuthorization.AuthenticationProject.service.UsersService;
import com.AuthenticationAndAuthorization.AuthenticationProject.utils.JWTUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173/")
public class AuthController {

    private final UsersService usersService;
    private final JWTUtil jwtUtil;
    private final AuthenticationManager authManager;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Users user) {

        String email = user.getEmail();
        String password = user.getPassword();

        try{
        Authentication authentication = authManager
                .authenticate(new UsernamePasswordAuthenticationToken(email, password));

        if (authentication.isAuthenticated()) {

            String token = jwtUtil.generateToken(email);

            Users existingUser = usersService.getUserByEmail(email);
            String role = existingUser.getRole().name();

            return ResponseEntity.ok(Map.of(
                    "token", token,
                    "role", role
            ));
        }
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid email or password");
        }
        catch (UsernameNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found. Kindly sign up.");
        } catch (org.springframework.security.authentication.BadCredentialsException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid password or email. Please try again.");
        }
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@Valid @RequestBody Users user) {

        String email = user.getEmail();

        try {
            Users existingUser = usersService.getUserByEmail(email);
            if (existingUser != null) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body("User already exists, Please Login");
            }
        }
        catch(UserNotFoundException ignored) {}

        String message = usersService.createUser(Users.builder().email(email).password(user.getPassword()).role(user.getRole()).build());

        return new ResponseEntity<>(message,HttpStatus.CREATED);
    }

}
