package com.example.apityster.controller;

import com.example.apityster.model.ApiProfile;
import com.example.apityster.service.ApiProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.apityster.dto.ApiResponseDto;
import com.example.apityster.service.ApiExecutionService;
import com.example.apityster.service.ApiExecutionHistoryService;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/profiles")
public class ProfileController {

    @Autowired
    private ApiProfileService apiProfileService;

    @Autowired
    private ApiExecutionService apiExecutionService;

    @Autowired
    private ApiExecutionHistoryService historyService;

    @GetMapping
    public String listProfiles(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails != null) {
            List<ApiProfile> profiles = apiProfileService.getProfilesByUser(userDetails.getUsername());
            model.addAttribute("profiles", profiles);
            model.addAttribute("username", userDetails.getUsername());
        }
        return "profiles/list";
    }

    @GetMapping("/test/{id}")
    public String testProfileForm(@PathVariable Long id, Model model, @AuthenticationPrincipal UserDetails userDetails,
                                  javax.servlet.http.HttpServletResponse response) {
        if (response != null) {
            response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
            response.setHeader("Pragma", "no-cache");
            response.setDateHeader("Expires", 0);
        }
        if (userDetails != null) {
            ApiProfile profile = apiProfileService.getProfileByIdAndUser(id, userDetails.getUsername());
            model.addAttribute("profile", profile);
            model.addAttribute("username", userDetails.getUsername());
        }
        return "profiles/test";
    }

    @PostMapping("/api/execute/{id}")
    @ResponseBody
    public ApiResponseDto executeProfile(@PathVariable Long id,
                                         @RequestBody(required = false) Map<String, String> payload,
                                         @AuthenticationPrincipal UserDetails userDetails,
                                         javax.servlet.http.HttpServletRequest servletRequest) {
        if (userDetails == null) {
            throw new RuntimeException("Unauthorized");
        }
        ApiProfile profile = apiProfileService.getProfileByIdAndUser(id, userDetails.getUsername());

        String url = payload != null && payload.containsKey("url") ? payload.get("url") : profile.getUrl();
        String method = payload != null && payload.containsKey("method") ? payload.get("method") : profile.getHttpMethod();
        String headers = payload != null && payload.containsKey("headers") ? payload.get("headers") : profile.getHeaders();
        String body = payload != null && payload.containsKey("body") ? payload.get("body") : profile.getJsonTemplate();

        String clientCookie = servletRequest.getHeader("Cookie");

        ApiResponseDto result = apiExecutionService.executeRequest(url, method, headers, body, clientCookie);
        historyService.logExecution(userDetails.getUsername(), profile, url, method, body, result);
        return result;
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
