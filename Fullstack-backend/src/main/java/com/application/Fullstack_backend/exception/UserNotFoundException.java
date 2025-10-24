package com.application.Fullstack_backend.exception;

public class UserNotFoundException extends RuntimeException{

    public UserNotFoundException(Long id){
        super ("could find the user id  "+id);

    }
}
