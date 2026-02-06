package com.example.assign_library.repository;

import com.example.assign_library.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Wrapping the return type in Optional is the safest modern way
    Optional<User> findByUsername(String username);
}