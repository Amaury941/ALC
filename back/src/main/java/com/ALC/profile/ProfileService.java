package com.ALC.profile;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor

public class ProfileService {
    private final ProfileRepository profileRepository;

    public Profile create(Profile profile) {
        if (profileRepository.existsByTag(profile.getTag())) {
            throw new IllegalArgumentException("Profile with tag " + profile.getTag() + " already exists.");
        }
        return profileRepository.save(profile);
    }
}
