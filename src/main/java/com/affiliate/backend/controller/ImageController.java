package com.affiliate.backend.controller;

import com.affiliate.backend.service.ImageService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/images")
public class ImageController {

    private final ImageService service;

    public ImageController(ImageService service) {
        this.service = service;
    }

    // POST /api/images/upload  (form-data, key = "file")
    @PostMapping("/upload")
    public Map<String, String> upload(@RequestParam("file") MultipartFile file) {
        String url = service.upload(file);
        return Map.of("url", url);   // {"url": "https://res.cloudinary.com/..."}
    }
}