package com.dev.service;

import com.dev.model.Image;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface UploadService
{
    void uploadToS3(String uuid, MultipartFile file) throws IOException;

    List<Image> getUserImages(String uuid);
}
