package com.example.demo.controller;

import com.example.demo.dto.request.JobRequestDTO;
import com.example.demo.dto.response.JobResponseDTO;
import com.example.demo.service.inter.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping
    public JobResponseDTO createJob(@RequestBody JobRequestDTO jobRequestDTO) {
        return jobService.createJob(jobRequestDTO);
    }

    @GetMapping
    public List<JobResponseDTO> getAllJobs() {
        return jobService.getAllJobs();
    }

    @GetMapping("/{id}")
    public JobResponseDTO getJobById(@PathVariable Long id) {
        return jobService.getJobById(id);
    }

    @PutMapping("/{id}")
    public JobResponseDTO updateJob(@PathVariable Long id, @RequestBody JobRequestDTO jobRequestDTO) {
        return jobService.updateJob(id, jobRequestDTO);
    }

    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return "Job with ID " + id + " has been deleted.";
    }
}
