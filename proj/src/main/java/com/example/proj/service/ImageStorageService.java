package com.example.proj.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Service
public class ImageStorageService {
    private final Path root;
    public ImageStorageService(@Value("${app.upload-dir}") String dir) throws IOException {
        root = Path.of(dir).toAbsolutePath().normalize();
        Files.createDirectories(root);
    }
    public String store(MultipartFile file) throws IOException {
        String type = String.valueOf(file.getContentType());
        String ext;
        if(type.equalsIgnoreCase("image/jpeg"))
            ext = ".jpg";
        else if(type.equalsIgnoreCase("image/png"))
            ext = ".png";
        else if(type.equalsIgnoreCase("image/webp"))
            ext = ".webp";
        else throw new ResponseStatusException(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Only JPG, PNG or WEBP");
        String name = UUID.randomUUID() + ext;
        file.transferTo(root.resolve(name));
        return "/uploads/" + name;
    }
}
