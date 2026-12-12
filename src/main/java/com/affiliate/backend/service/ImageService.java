package com.affiliate.backend.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class ImageService {

    private final Cloudinary cloudinary;   // Config madhun Spring deto

    public ImageService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    public String upload(MultipartFile file) {

        // Rule 1: file rikami nasli pahije
        if (file.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        // Rule 2: fakt image chalel (jpg, png, webp...). pdf/exe nako
        String type = file.getContentType();
        if (type == null || !type.startsWith("image/")) {
            throw new IllegalArgumentException("Only image files are allowed");
        }

        try {
            // Cloudinary var upload kar, "affiliate-products" navacha folder madhe
            Map result = cloudinary.uploader().upload(
                    file.getBytes(),
                    ObjectUtils.asMap("folder", "affiliate-products")
            );

            // Cloudinary parat map deto, tyatla "secure_url" (https link) ghe
            return result.get("secure_url").toString();

        } catch (IOException e) {
            throw new IllegalStateException("Image upload failed", e);
        }
    }
}