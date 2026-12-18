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

    @ExceptionHandler(value = MovieNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleMovieNotFoundException(MovieNotFoundException ex)
    {
        return new ErrorResponse(false,ex.getMessage());
    }

    @ExceptionHandler(value = MovieAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleMovieAlreadyExistsException(MovieAlreadyExistsException ex)
    {
        return new ErrorResponse(false,ex.getMessage());
    }
}
