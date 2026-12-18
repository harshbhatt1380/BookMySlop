package com.example.moviebooking.repository;

import com.example.moviebooking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer>
{
    User findByEmail(String email);
    
    User findByContactNo(String contactNo);
}