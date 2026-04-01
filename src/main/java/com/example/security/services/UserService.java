package com.example.security.services;

import com.example.security.DTO.UserReq;
import com.example.security.DTO.UserRes;
import com.example.security.entities.User;
import com.example.security.entities.enums.Role;
import com.example.security.repositories.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    public final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public UserRes createUser(UserReq req) {
        User user =  new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(Role.ROLE_USER);
        userRepo.save(user);

        return new UserRes(user);
    }
}
