package com.example.assign_library.service;

import com.example.assign_library.dto.UserDto;
import com.example.assign_library.entity.User;
import com.example.assign_library.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Arrays;

@Service
public class UserServiceImpl implements UserService {
    @Autowired private UserRepository userRepository;
    @Autowired private BCryptPasswordEncoder passwordEncoder;

    @Override
    public void save(UserDto userDto) {
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail()); // This will now work correctly

        // Encrypt the password so the user can actually log in later
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        // Assign Role for Read-Only access
        user.setRoles(Arrays.asList("ROLE_USER"));

        userRepository.save(user);
    }

    @Override
    public User findByUsername(String username) {
        return null;
    }

    @Override
    public void save(User user) {

    }


}