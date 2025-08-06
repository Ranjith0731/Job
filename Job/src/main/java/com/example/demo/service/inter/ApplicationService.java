package com.example.demo.service.inter;

import com.example.demo.dto.request.ApplicationRequestDTO;
import com.example.demo.entity.Application;
import com.example.demo.entity.User;

import java.time.LocalDate;
import java.util.List;

public interface ApplicationService {
    Application applyToJob(ApplicationRequestDTO applicationRequest);
}
