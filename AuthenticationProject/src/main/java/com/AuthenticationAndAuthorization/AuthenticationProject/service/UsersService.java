package com.AuthenticationAndAuthorization.AuthenticationProject.service;

import com.AuthenticationAndAuthorization.AuthenticationProject.exceptionhandler.UserNotFoundException;
import com.AuthenticationAndAuthorization.AuthenticationProject.model.Users;
import com.AuthenticationAndAuthorization.AuthenticationProject.repository.UsersRepo;
import com.AuthenticationAndAuthorization.AuthenticationProject.security.SecurityConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsersService {

    private final PasswordEncoder passwordEncoder;
    private final UsersRepo usersRepo;


    public String createUser(Users user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        usersRepo.save(user);
        return "Signed up successfully";
    }

    public Users getUserByEmail(String email) {
        return usersRepo.findByEmail(email)
                .orElseThrow(()-> new UserNotFoundException("User Not Found!"));
    }

}
