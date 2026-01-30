package com.example.jwtPracticce.service;
import com.example.jwtPracticce.entity.Role;
import com.example.jwtPracticce.entity.User;
import com.example.jwtPracticce.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService{
       @Autowired
    UserRepo userRepo;
       @Autowired
    PasswordEncoder passwordEncoder;
       @Transactional
    public void createUser(User user) {
        Optional<User> data=userRepo.findUserByUsername(user.getUsername());
        if (data.isPresent()) throw new RuntimeException("User Already exist"+user.getUsername());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.USER);
        userRepo.save(user);
    }
}
