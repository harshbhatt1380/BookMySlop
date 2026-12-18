package com.example.moviebooking.exceptions;

public class MovieNotFoundException extends RuntimeException 
{
    public MovieNotFoundException(String message)
    {
        super(message);
    }    
}
