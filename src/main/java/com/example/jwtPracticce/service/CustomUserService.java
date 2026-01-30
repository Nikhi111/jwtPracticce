package com.example.jwtPracticce.service;

import com.example.jwtPracticce.entity.CustomUserDetails;
import com.example.jwtPracticce.entity.User;
import com.example.jwtPracticce.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserService  implements UserDetailsService {
    @Autowired
    UserRepo userRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user=userRepo.findUserByUsername((username)).orElseThrow(()->new RuntimeException("user not found"));
        System.out.println(user.toString());
        return new CustomUserDetails(user);
    }
}
