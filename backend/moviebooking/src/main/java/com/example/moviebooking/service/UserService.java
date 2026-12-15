package com.example.moviebooking.service;

import org.springframework.stereotype.Service;

import com.example.moviebooking.DTO.RequestDTO.UserRequestDTO;
import com.example.moviebooking.DTO.ResponseDTO.UserResponseDTO;
import com.example.moviebooking.entity.User;
import com.example.moviebooking.exceptions.UserAlreadyExistsException;
import com.example.moviebooking.repository.UserRepository;

@Service 
public class UserService 
{
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository)
    {
        this.userRepository=userRepository;
    }

    public UserResponseDTO registerUser(UserRequestDTO userRequest)
    {
        if(userRepository.findByEmail(userRequest.getEmail())==null)
        {
            if(userRepository.findByContactNo(userRequest.getContactNo())==null)
            {
                User user = new User(userRequest.getName(),userRequest.getPassword(),userRequest.getEmail(),userRequest.getContactNo());
                userRepository.save(user);
                return new UserResponseDTO(true, "User created successfully", user.getName(), user.getContactNo(), user.getEmail());
            }
            else
            {
                throw new UserAlreadyExistsException("contact number already registered with another account thus registration of new account failed");
            }
        }
        else
        {
            throw new UserAlreadyExistsException("email already registered with another account thus registration of new account failed");
        }
    }
}
