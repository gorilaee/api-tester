package com.example.apityster.service;

import com.example.apityster.model.ApiProfile;
import com.example.apityster.model.User;
import com.example.apityster.repository.ApiProfileRepository;
import com.example.apityster.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApiProfileService {

    @Autowired
    private ApiProfileRepository apiProfileRepository;

    @Autowired
    private UserRepository userRepository;

    public List<ApiProfile> getProfilesByUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
        return apiProfileRepository.findByUserId(user.getId());
    }

    public ApiProfile getProfileByIdAndUser(Long id, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
        return apiProfileRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new RuntimeException("Profile not found or access denied"));
    }

    public ApiProfile saveProfile(ApiProfile profile, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        if (profile.getJsonTemplate() != null && !profile.getJsonTemplate().trim().isEmpty()) {
            try {
                new com.fasterxml.jackson.databind.ObjectMapper().readTree(profile.getJsonTemplate());
            } catch (Exception e) {
                throw new IllegalArgumentException("Invalid JSON format in JSON Request Template: " + e.getMessage());
            }
        }

        profile.setUser(user);
        return apiProfileRepository.save(profile);
    }

    public void deleteProfile(Long id, String username) {
        ApiProfile profile = getProfileByIdAndUser(id, username);
        apiProfileRepository.delete(profile);
    }
}
