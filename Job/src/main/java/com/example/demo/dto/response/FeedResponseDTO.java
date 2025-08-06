package com.example.demo.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeedResponseDTO {

    private Long id;
    private String content;
    private String imageUrl;
    private String videoUrl;
    private String userName;
    private String userEmail;
    private LocalDateTime createdAt;
}