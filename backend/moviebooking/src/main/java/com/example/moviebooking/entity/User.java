package com.example.moviebooking.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name="users") 
public class User 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "username cannot be blank")
    private String name;

    @NotBlank(message = "Password cannot be blank")
    private String password;

    @Column(unique = true)
    @NotBlank(message = "Email cannot be blank")
    private String email;
    
    @Column(unique=true)
    @NotBlank(message = "Contact number cannot be blank")
    private String contactNo;
    
    protected User()
    {

    }

    public User(String name,String password,String email,String contactNo)
    {
        this.name=name;
        this.password=password;
        this.contactNo=contactNo;
        this.email=email;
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

    public  String getContactNo()
    {
        return contactNo;
    }

    public Integer getId()
    {
        return id;
    }
}
