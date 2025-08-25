package com.AuthenticationAndAuthorization.AuthenticationProject.controller;

import com.AuthenticationAndAuthorization.AuthenticationProject.exceptionhandler.UserNotFoundException;
import com.AuthenticationAndAuthorization.AuthenticationProject.model.UserRole;
import com.AuthenticationAndAuthorization.AuthenticationProject.model.Users;
import com.AuthenticationAndAuthorization.AuthenticationProject.service.UsersService;
import com.AuthenticationAndAuthorization.AuthenticationProject.utils.JWTUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173/")
public class OAuthController {

    private final UsersService usersService;
    private final JWTUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @GetMapping("/loginSuccess")
    public ResponseEntity<?> loginSuccess(Authentication authentication) {

        if (authentication == null || !(authentication.getPrincipal() instanceof OAuth2User)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Authentication failed!");
        }

        OAuth2User oauthUser = (OAuth2User) authentication.getPrincipal();

        String email = oauthUser.getAttribute("email");

        Users user;
        try {
            user = usersService.getUserByEmail(email);
        } catch (UserNotFoundException e) {
            user = new Users();
            user.setEmail(email);
            user.setRole(UserRole.USER);
            user.setPassword(passwordEncoder.encode(email));
            usersService.createUser(user);
        }

        String token = jwtUtil.generateToken(email);

        return ResponseEntity.ok(Map.of(
                "token", token,
                "role", user.getRole()
        ));
    }

    @GetMapping("/loginFailure")
    public ResponseEntity<?> loginFailure() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Google login failed!");
    }
}
