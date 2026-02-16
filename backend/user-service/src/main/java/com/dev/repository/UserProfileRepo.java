package com.dev.repository;

import com.dev.model.UserProfile;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserProfileRepo extends MongoRepository<UserProfile,String>
{
    Optional<UserProfile> findByUuid(String uuid);
}
