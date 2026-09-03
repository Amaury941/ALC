package com.ALC.profile;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor

public class ProfileController {
    private final ProfileService profileService; 
    private final ProfileRepository repo;

    @GetMapping("/profiles")
    public List<Profile> getAllProfiles() {    
        return repo.findAll().stream().toList();

    }
}