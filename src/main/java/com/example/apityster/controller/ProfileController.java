package com.example.apityster.controller;

import com.example.apityster.model.ApiProfile;
import com.example.apityster.service.ApiProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/profiles")
public class ProfileController {

    @Autowired
    private ApiProfileService apiProfileService;

    @GetMapping
    public String listProfiles(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails != null) {
            List<ApiProfile> profiles = apiProfileService.getProfilesByUser(userDetails.getUsername());
            model.addAttribute("profiles", profiles);
            model.addAttribute("username", userDetails.getUsername());
        }
        return "profiles/list";
    }

    @GetMapping("/new")
    public String createProfileForm(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails != null) {
            model.addAttribute("profile", new ApiProfile());
            model.addAttribute("username", userDetails.getUsername());
            model.addAttribute("isEdit", false);
        }
        return "profiles/form";
    }

    @PostMapping
    public String saveProfile(@ModelAttribute ApiProfile profile, @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails != null) {
            apiProfileService.saveProfile(profile, userDetails.getUsername());
        }
        return "redirect:/profiles";
    }

    @GetMapping("/edit/{id}")
    public String editProfileForm(@PathVariable Long id, Model model, @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails != null) {
            ApiProfile profile = apiProfileService.getProfileByIdAndUser(id, userDetails.getUsername());
            model.addAttribute("profile", profile);
            model.addAttribute("username", userDetails.getUsername());
            model.addAttribute("isEdit", true);
        }
        return "profiles/form";
    }

    @PostMapping("/update/{id}")
    public String updateProfile(@PathVariable Long id, @ModelAttribute ApiProfile profileDetails, @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails != null) {
            ApiProfile existingProfile = apiProfileService.getProfileByIdAndUser(id, userDetails.getUsername());
            existingProfile.setName(profileDetails.getName());
            existingProfile.setUrl(profileDetails.getUrl());
            existingProfile.setHttpMethod(profileDetails.getHttpMethod());
            existingProfile.setHeaders(profileDetails.getHeaders());
            existingProfile.setJsonTemplate(profileDetails.getJsonTemplate());
            apiProfileService.saveProfile(existingProfile, userDetails.getUsername());
        }
        return "redirect:/profiles";
    }

    @GetMapping("/delete/{id}")
    public String deleteProfile(@PathVariable Long id, @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails != null) {
            apiProfileService.deleteProfile(id, userDetails.getUsername());
        }
        return "redirect:/profiles";
    }
}
