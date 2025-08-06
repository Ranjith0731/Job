package com.example.demo.service.impl;

import com.example.demo.dto.request.ApplicationRequestDTO;
import com.example.demo.dto.response.ApplicationResponseDTO;
import com.example.demo.entity.Application;
import com.example.demo.entity.Job;
import com.example.demo.entity.User;
import com.example.demo.repository.ApplicationRepository;
import com.example.demo.repository.JobRepository;
import com.example.demo.service.inter.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private JobRepository jobRepository;

    @Override
    public Application applyToJob(ApplicationRequestDTO request) {
        Job job = jobRepository.findById(request.getJobId())
                .orElseThrow(() -> new RuntimeException("Job not found with ID: " + request.getJobId()));

        if (request.getResume().isEmpty()) {
            throw new RuntimeException("Resume file is empty");
        }

        String uploadDir = "uploads/";
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String filePath = uploadDir + request.getResume().getOriginalFilename();
        try {
            request.getResume().transferTo(new File(filePath));
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload resume", e);
        }

        Application app = mapToEntity(request, job, filePath);
        return applicationRepository.save(app);
    }


    // ----------------------------------
    // 🔽 Mapping Methods
    // ----------------------------------

    private Application mapToEntity(ApplicationRequestDTO request, Job job, String filePath) {
        Application app = new Application();
        app.setName(request.getName());
        app.setEmail(request.getEmail());
        app.setResumePath(filePath);
        app.setJob(job);
        app.setAppliedAt(LocalDateTime.now());
        return app;
    }

    private ApplicationResponseDTO mapToResponseDTO(Application app) {
        return ApplicationResponseDTO.builder()
                .id(app.getId())
                .userId(null)  // Fill this properly if userId is used
                .jobId(app.getJob().getId())
                .appliedAt(app.getAppliedAt().toString())  // converting LocalDateTime to String
                .build();
    }

}
