package com.example.demo.service.inter;

import com.example.demo.dto.request.JobRequestDTO;
import com.example.demo.dto.response.JobResponseDTO;

import java.util.List;

public interface JobService {
    JobResponseDTO createJob(JobRequestDTO jobRequestDTO);
    List<JobResponseDTO> getAllJobs();
    JobResponseDTO getJobById(Long id);
    JobResponseDTO updateJob(Long id, JobRequestDTO jobRequestDTO);
    void deleteJob(Long id);
}
