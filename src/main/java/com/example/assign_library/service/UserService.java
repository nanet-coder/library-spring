package com.example.assign_library.service;

import com.example.assign_library.dto.UserDto;
import com.example.assign_library.entity.User;

public interface UserService {
    void save(UserDto userDto);

    User findByUsername(String username);

    void save(User user);
    // boolean existsByUsername(String username); // Add this if you need it
}