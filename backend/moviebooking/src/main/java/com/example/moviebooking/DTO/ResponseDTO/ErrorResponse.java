package com.example.moviebooking.DTO.ResponseDTO;

public class ErrorResponse 
{
    boolean success;
    String message;
    
    public ErrorResponse(boolean success,String message)
    {
        this.success=success;
        this.message=message;
    }

    public String getMessage()
    {
        return message;
    }

    public boolean isSuccess()
    {
        return success;
    }
}
