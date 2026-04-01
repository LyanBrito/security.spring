package com.example.security.DTO;

import com.example.security.entities.enums.Role;
import lombok.Data;

@Data
public class UserReq {
    private String name;
    private String email;
    private String password;
}
