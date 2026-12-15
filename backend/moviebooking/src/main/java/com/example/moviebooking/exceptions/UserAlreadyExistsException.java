package com.example.moviebooking.exceptions;

public class UserAlreadyExistsException extends RuntimeException 
{
    public UserAlreadyExistsException(String message)
    {
        super(message);
    }
}
