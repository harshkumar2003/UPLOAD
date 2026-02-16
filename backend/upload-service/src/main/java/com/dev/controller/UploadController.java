package com.dev.controller;

import com.dev.service.UploadService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/upload")
@AllArgsConstructor
public class UploadController
{
    private final UploadService uploadService;

    @PostMapping()
    public ResponseEntity<?> upload(@RequestParam("file")MultipartFile file, Authentication authentication) throws IOException
    {
        String uuid = authentication.getName();
        uploadService.uploadToS3(uuid,file);
        return ResponseEntity.ok("Image Uploaded");
    }

    @GetMapping
    public ResponseEntity<?> getMyImages(Authentication authentication)
    {
        String uuid = authentication.getName();
        return ResponseEntity.ok(uploadService.getUserImages(uuid));
    }

}
