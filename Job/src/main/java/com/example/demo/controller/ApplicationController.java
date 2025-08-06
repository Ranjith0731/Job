package com.example.demo.controller;

import com.example.demo.dto.request.ApplicationRequestDTO;
import com.example.demo.entity.User;
import com.example.demo.service.inter.ApplicationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "http://localhost:3001")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @PostMapping
    public ResponseEntity<String> applyToJob(@ModelAttribute @Valid ApplicationRequestDTO applicationRequest) {
        applicationService.applyToJob(applicationRequest);
        return ResponseEntity.ok("Application submitted successfully.");
    }
}


//Bookmark / Save Job Feature – for users to save interesting jobs.
//Job Alerts Based on User Preferences like notifications
//Job Search & Filter Functionality