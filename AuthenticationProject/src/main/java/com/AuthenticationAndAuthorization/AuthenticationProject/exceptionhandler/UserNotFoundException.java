package com.AuthenticationAndAuthorization.AuthenticationProject.exceptionhandler;

import org.springframework.stereotype.Component;


public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String message) {
        super(message);
    }
}
