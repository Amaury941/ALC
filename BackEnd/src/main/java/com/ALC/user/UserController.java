package com.ALC.user;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class UserController {
    private UserRepository repo;

    public UserController(UserRepository arg1) {
        this.repo = arg1;
    }

    @GetMapping("/user")
    public List<User> handleUserGET() {
        return repo.findAll().stream().toList();
    }
}
