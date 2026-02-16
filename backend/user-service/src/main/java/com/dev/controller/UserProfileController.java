package com.dev.controller;

import com.dev.DTO.Request.ProfileRequest;
import com.dev.service.UserProfileService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserProfileController
{
    private final UserProfileService userProfileService;

    @PostMapping("/profile")
    public ResponseEntity<?> createProfile(@RequestBody ProfileRequest request, Authentication authentication)
    {
        String uuid = authentication.getName();

        userProfileService.createProfile(uuid,request);
        return ResponseEntity.ok("Profile Created");
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(Authentication authentication)
    {
        String uuid = authentication.getName();
        return ResponseEntity.ok(userProfileService.getProfile(uuid));
    }

}
