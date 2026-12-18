package com.example.moviebooking.exceptions;

public class MovieAlreadyExistsException extends RuntimeException 
{
    public MovieAlreadyExistsException(String message)
    {
        super(message);
    }
}
