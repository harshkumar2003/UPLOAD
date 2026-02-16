package com.dev.service.impl;

import com.dev.model.Image;
import com.dev.repository.ImageRepo;
import com.dev.service.UploadService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Service

public class UploadServiceImpl implements UploadService
{
    private final ImageRepo imageRepo;

    private final S3Client s3Client;

    @Value("${aws.bucketName}")
    private String bucketName;

    public UploadServiceImpl(S3Client s3Client , ImageRepo imageRepo)
    {
        this.s3Client = s3Client;
        this.imageRepo = imageRepo;
    }

    @Override
    public void uploadToS3(String uuid, MultipartFile file) throws IOException
    {
        if (!file.getContentType().startsWith("image/")) {
            throw new RuntimeException("Only image files allowed");
        }

        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();

        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(filename)
                .contentType(file.getContentType())
                .build();

        s3Client.putObject(request, RequestBody.fromBytes(file.getBytes()));
        String imageUrl =  "https://" + bucketName + ".s3.amazonaws.com/" + filename;

        Image image = new Image();
        image.setUuid(uuid);
        image.setImageUrl(imageUrl);
        image.setCreatedAt(LocalDateTime.now());

        imageRepo.save(image);

    }

    @Override
    public List<Image> getUserImages(String uuid)
    {
        return imageRepo.findByUuid(uuid);
    }
}
