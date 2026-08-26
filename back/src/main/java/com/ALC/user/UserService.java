package com.ALC.user;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.ALC.user.DTO.DTOCreateUser;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder;

    public List<User> getAll() {
        return repo.findAll().stream().toList();
    }

    public User create(DTOCreateUser dto) {
        if (repo.existsByEmail(dto.email())) {
            throw new RuntimeException("User with email " + dto.email() + " already exists");
        }
        User user = new User();
        user.setEmail(dto.email());
        user.setPassword(encoder.encode(dto.password()));
        return repo.save(user);
    }
}
