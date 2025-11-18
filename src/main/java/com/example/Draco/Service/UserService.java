package com.example.Draco.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Draco.Model.Users;
import com.example.Draco.Repo.UserRepo;

@Service
public class UserService {
    @Autowired
    UserRepo repo;

    public Users register(Users user) {
        return repo.save(user);
    }
}