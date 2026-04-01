package com.example.security.DTO;

import com.example.security.entities.User;
import com.example.security.entities.enums.Role;
import lombok.Data;

@Data
public class UserRes {
    private String name;
    private String email;
    private Role role;

    public UserRes(User user) {
        this.name = user.getName();
        this.email = user.getEmail();
    }
}
