package com.example.Draco.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Draco.Model.Users;
import com.example.Draco.Service.UserService;

@RestController
public class UserController {
    @Autowired
    UserService service;

    @PostMapping("/register")
    public Users register(@RequestBody Users user) {
        user.setPassword(new BCryptPasswordEncoder(10).encode(user.getPassword()));

        return service.register(user);
    }
}