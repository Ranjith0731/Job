package com.example.demo.controller;

import com.example.demo.dto.request.CommentRequestDTO;
import com.example.demo.dto.response.CommentResponseDTO;
import com.example.demo.dto.request.FeedRequestDTO;
import com.example.demo.dto.response.FeedResponseDTO;
import com.example.demo.service.inter.FeedService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feeds")
@RequiredArgsConstructor
public class FeedController {

    private final FeedService feedService;

    @PostMapping
    public ResponseEntity<FeedResponseDTO> createFeed(@Valid @RequestBody FeedRequestDTO requestDTO) {
        return ResponseEntity.ok(feedService.createFeed(requestDTO));
    }

    @GetMapping
    public ResponseEntity<List<FeedResponseDTO>> getAllFeeds() {
        return ResponseEntity.ok(feedService.getAllFeeds());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FeedResponseDTO> getFeedById(@PathVariable Long id) {
        return ResponseEntity.ok(feedService.getFeedById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeed(@PathVariable Long id) {
        feedService.deleteFeed(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{feedId}/like")
    public ResponseEntity<String> likeFeed(@PathVariable Long feedId, @RequestParam Long userId) {
        feedService.likeFeed(feedId, userId);
        return ResponseEntity.ok("Feed liked successfully");
    }

    @PostMapping("/comment")
    public ResponseEntity<CommentResponseDTO> commentOnFeed(@RequestBody @Valid CommentRequestDTO dto) {
        return ResponseEntity.ok(feedService.commentOnFeed(dto));
    }

    @GetMapping("/{feedId}/comments")
    public ResponseEntity<List<CommentResponseDTO>> getComments(@PathVariable Long feedId) {
        return ResponseEntity.ok(feedService.getComments(feedId));
    }
}