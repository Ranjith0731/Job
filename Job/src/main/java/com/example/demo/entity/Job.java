package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String company;
    private String type;
    private String location;
    private String description;
    private double salary;
    private String experience;
    private String skillsRequired;

    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL)
    private List<Application> applications;
}