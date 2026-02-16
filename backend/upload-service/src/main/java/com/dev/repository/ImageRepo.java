package com.dev.repository;

import com.dev.model.Image;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ImageRepo extends MongoRepository<Image,String>
{
    List<Image> findByUuid(String uuid);
}
