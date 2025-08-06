package com.example.demo.dto.request;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JobRequestDTO {
    private String title;
    private String description;
    private String location;
    private String postedBy;
}
