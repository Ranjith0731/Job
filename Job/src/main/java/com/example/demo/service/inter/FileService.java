package com.example.demo.service.inter;

import jakarta.annotation.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileService {
    String upload(MultipartFile file) throws IOException;
    ResponseEntity<Resource> download(String filename) throws IOException;
}