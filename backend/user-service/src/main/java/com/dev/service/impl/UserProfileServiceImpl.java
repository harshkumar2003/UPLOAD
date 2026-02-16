package com.dev.service.impl;

import com.dev.DTO.Request.ProfileRequest;
import com.dev.DTO.Response.ProfileResponse;
import com.dev.model.UserProfile;
import com.dev.repository.UserProfileRepo;
import com.dev.service.UserProfileService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class UserProfileServiceImpl implements UserProfileService
{
    private final UserProfileRepo userProfileRepo;

    @Override
    public void createProfile(String uuid ,ProfileRequest request)
    {
        if(userProfileRepo.findByUuid(uuid).isPresent())
        {
            throw new RuntimeException("Profile Already Created");
        }

        UserProfile profile = new UserProfile();
        profile.setUuid(uuid);
        profile.setName(request.getName());
        profile.setPhone(request.getPhone());


        userProfileRepo.save(profile);
    }

    @Override
    public ProfileResponse getProfile(String uuid)
    {
        UserProfile profile = userProfileRepo.findByUuid(uuid).orElseThrow(()-> new RuntimeException("Profile Not Found"));

        ProfileResponse profileResponse = new ProfileResponse();

        profileResponse.setName(profile.getName());
        profileResponse.setPhone(profile.getPhone());

        return profileResponse;
    }

}
