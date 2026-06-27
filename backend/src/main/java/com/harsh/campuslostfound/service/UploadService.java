package com.harsh.campuslostfound.service;

import com.harsh.campuslostfound.exception.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Service
public class UploadService {
    private final Path uploadDir = Path.of("uploads");

    public String save(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("Please choose an image to upload.");
        }
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new BadRequestException("Only image files are allowed.");
        }
        try {
            Files.createDirectories(uploadDir);
            String original = file.getOriginalFilename() == null ? "image" : file.getOriginalFilename();
            String extension = original.contains(".") ? original.substring(original.lastIndexOf(".")) : "";
            String filename = UUID.randomUUID() + extension;
            Files.copy(file.getInputStream(), uploadDir.resolve(filename));
            return "/uploads/" + filename;
        } catch (IOException ex) {
            throw new BadRequestException("Could not upload image.");
        }
    }
}
