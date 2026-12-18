package com.example.moviebooking.DTO.RequestDTO;

import jakarta.validation.constraints.NotBlank;

public class UserRequestDTO 
{
    @NotBlank(message="username cannot be blank")
    private String name;

    @NotBlank(message="password cannot be blank")
    private String password;

    @NotBlank(message="email cannot be blank")
    private String email;

    @NotBlank(message = "contact number cannot be blank")
    private String contactNo; 
    
    public UserRequestDTO(String name,String password,String email,String contactNo)
    {
        this.name=name;
        this.email=email;
        this.contactNo=contactNo;
        this.password=password;
    }

    public void setName(String name)
    {
        this.name=name;
    }

    public void setEmail(String email)
    {
        this.email=email;
    }

    public void setPassword(String password)
    {
        this.password=password;
    }

    public void setContactNo(String contactNo)
    {
        this.contactNo=contactNo;
    }

    public String getName()
    {
        return name;
    }

    public String getEmail()
    {
        return email;
    }

    public String getPassword()
    {
        return password;
    }

    public String getContactNo()
    {
        return contactNo;
    }
}
