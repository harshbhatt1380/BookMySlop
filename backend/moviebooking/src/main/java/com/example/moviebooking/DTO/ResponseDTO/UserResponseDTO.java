package com.example.moviebooking.DTO.ResponseDTO;

public class UserResponseDTO 
{
    boolean success;
    String message;
    String name;
    String contactNo;
    String email;
    
    public UserResponseDTO(boolean success,String message,String name,String contactNo,String email)
    {
        this.success=success;
        this.message=message;
        this.name=name;
        this.contactNo=contactNo;
        this.email=email;
    }

    public String getEmail()
    {
        return email;
    }

    public String getContactNo()
    {
        return contactNo;
    }

    public String getName()
    {
        return name;
    }

    public boolean isSuccess()
    {
        return success;
    }

    public String getMessage()
    {
        return message;
    }
}
