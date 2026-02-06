package com.example.assign_library.dto;

import lombok.*;

@Data // This automatically creates Getter, Setter, and NoArgs/AllArgs constructors
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private String username;
    private String email;    // You were missing this field!
    private String password;

    // REMOVE the manual empty getEmail() method you had before
}