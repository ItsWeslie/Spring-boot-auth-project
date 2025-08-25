package com.AuthenticationAndAuthorization.AuthenticationProject.service;

import com.AuthenticationAndAuthorization.AuthenticationProject.model.UserPrincipal;
import com.AuthenticationAndAuthorization.AuthenticationProject.model.Users;
import com.AuthenticationAndAuthorization.AuthenticationProject.repository.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    UsersRepo usersRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Users user = usersRepo.findByEmail(email).orElse(null);
        if (user == null) {
            throw new UsernameNotFoundException(email);
        }

        return new UserPrincipal(user);
    }
}
