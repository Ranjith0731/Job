package com.example.demo.service.impl;

import com.example.demo.dto.request.JobRequestDTO;
import com.example.demo.dto.response.JobResponseDTO;
import com.example.demo.entity.Job;
import com.example.demo.repository.JobRepository;
import com.example.demo.service.inter.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    @Override
    public JobResponseDTO createJob(JobRequestDTO jobRequestDTO) {
        Job job = mapToEntity(jobRequestDTO);
        Job savedJob = jobRepository.save(job);
        return mapToResponseDTO(savedJob);
    }

    @Override
    public List<JobResponseDTO> getAllJobs() {
        return jobRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public JobResponseDTO getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with ID: " + id));
        return mapToResponseDTO(job);
    }

    @Override
    public JobResponseDTO updateJob(Long id, JobRequestDTO jobRequestDTO) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with ID: " + id));

        Job updatedJob = mapToEntity(job, jobRequestDTO);
        updatedJob = jobRepository.save(updatedJob);
        return mapToResponseDTO(updatedJob);
    }

    @Override
    public void deleteJob(Long id) {
        if (!jobRepository.existsById(id)) {
            throw new RuntimeException("Job not found with ID: " + id);
        }
        jobRepository.deleteById(id);
    }

    // ---------------------
    // 🔽 Mapping Methods
    // ---------------------

    private JobResponseDTO mapToResponseDTO(Job job) {
        return JobResponseDTO.builder()
                .id(job.getId())
                .title(job.getTitle())
                .description(job.getDescription())
                .location(job.getLocation())
                .build();
    }

    private Job mapToEntity(JobRequestDTO dto) {
        return Job.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .location(dto.getLocation())
                .build();
    }

    // Overloaded version for updating an existing job
    private Job mapToEntity(Job existingJob, JobRequestDTO dto) {
        existingJob.setTitle(dto.getTitle());
        existingJob.setDescription(dto.getDescription());
        existingJob.setLocation(dto.getLocation());
        return existingJob;
    }

    // Optional: convert back from response DTO to entity (if needed)
    private Job mapToEntity(JobResponseDTO dto) {
        return Job.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .description(dto.getDescription())
                .location(dto.getLocation())
                .build();
    }
}
