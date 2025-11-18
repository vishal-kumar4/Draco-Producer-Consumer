package com.example.Draco.Repo;

import com.example.Draco.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<Users, Integer> {
    // to use in MyUserDetailsService
    Users findByUsername(String username);
}