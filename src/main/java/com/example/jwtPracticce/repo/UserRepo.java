package com.example.jwtPracticce.repo;

import com.example.jwtPracticce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User,Integer> {
      Optional<User> findUserByUsername(String username);
}
