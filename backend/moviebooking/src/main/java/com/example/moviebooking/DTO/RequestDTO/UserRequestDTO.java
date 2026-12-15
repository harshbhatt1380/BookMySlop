package com.example.moviebooking.DTO.RequestDTO;

public class UserRequestDTO 
{
    private String name;
    private String password;
    private String email;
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
