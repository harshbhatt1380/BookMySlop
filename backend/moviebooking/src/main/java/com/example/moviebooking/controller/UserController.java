package com.example.moviebooking.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.moviebooking.DTO.RequestDTO.UserRequestDTO;
import com.example.moviebooking.DTO.ResponseDTO.UserResponseDTO;
import com.example.moviebooking.service.UserService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/users") 
public class UserController 
{
    private final UserService userService;

    public UserController(UserService userService)
    {
        this.userService=userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> registerUser(@RequestBody UserRequestDTO userEntity) 
    {
        UserResponseDTO response = userService.registerUser(userEntity);
        if(response.isSuccess())
        {
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }
        else
        {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }   
        
    }
    
}
