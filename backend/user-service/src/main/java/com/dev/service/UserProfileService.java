package com.dev.service;

import com.dev.DTO.Request.ProfileRequest;
import com.dev.DTO.Response.ProfileResponse;

public interface UserProfileService
{
    void createProfile(String uuid,ProfileRequest profileRequest);
    ProfileResponse getProfile(String uuid);
}
