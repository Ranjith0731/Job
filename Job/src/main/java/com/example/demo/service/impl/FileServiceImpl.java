package com.example.demo.service.impl;

import com.example.demo.service.inter.FileService;
import jakarta.annotation.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService {

    private final Path root = Paths.get("uploads");

    public FileServiceImpl() throws IOException {
        Files.createDirectories(root);
    }

    @Override
    public String upload(MultipartFile file) throws IOException {
        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path destination = root.resolve(filename);

        // Optional: check for potential security issues (e.g., path traversal)
        if (!destination.normalize().startsWith(root)) {
            throw new SecurityException("Invalid file path");
        }

        Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);
        return filename;
    }

    @Override
    public ResponseEntity<Resource> download(String filename) throws IOException {
        Path filePath = root.resolve(filename).normalize();
        UrlResource resource = new UrlResource(filePath.toUri());

        if (!resource.exists() || !resource.isReadable()) {
            throw new FileNotFoundException("File not found: " + filename);
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                .body((Resource) resource);
    }
}
