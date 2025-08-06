package com.example.demo.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeedRequestDTO {

    @NotBlank
    private String content;

    private String imageUrl; // optional
    private String videoUrl; // optional

    @NotNull
    private Long userId;
}
