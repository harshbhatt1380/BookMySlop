package com.example.moviebooking.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.moviebooking.DTO.ResponseDTO.ErrorResponse;

@RestControllerAdvice 
public class GlobalExceptionHandler 
{
    @ExceptionHandler(value = UserAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleUserAlreadyExist(UserAlreadyExistsException ex)
    {
        return new ErrorResponse(false,ex.getMessage());
    }

    @ExceptionHandler(value = MovieException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleMovieException(MovieException ex)
    {
        return new ErrorResponse(false,ex.getMessage());
    }
}
