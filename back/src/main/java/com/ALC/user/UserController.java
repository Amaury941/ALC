package com.ALC.user;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ALC.user.DTO.DTOCreateUser;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor

public class UserController {
    private final UserService service;
    private final UserRepository repo;

    @GetMapping("/user")
    public List<User> handleUserGET() {
        return repo.findAll().stream().toList();
    }

    @GetMapping("/user/{id}")
    public User handleUserGETById(@PathVariable UUID id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping("/user")
    public User handleUserPOST(@RequestBody DTOCreateUser dto) {
        return service.create(dto);
    }
}
