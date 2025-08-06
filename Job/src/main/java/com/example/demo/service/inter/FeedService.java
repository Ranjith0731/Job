package com.example.demo.service.inter;

import com.example.demo.dto.request.CommentRequestDTO;
import com.example.demo.dto.response.CommentResponseDTO;
import com.example.demo.dto.request.FeedRequestDTO;
import com.example.demo.dto.response.FeedResponseDTO;

import java.util.List;

public interface FeedService {
    FeedResponseDTO createFeed(FeedRequestDTO requestDTO);
    List<FeedResponseDTO> getAllFeeds();
    FeedResponseDTO getFeedById(Long id);
    void deleteFeed(Long id);
    void likeFeed(Long feedId, Long userId);
    CommentResponseDTO commentOnFeed(CommentRequestDTO dto);
    List<CommentResponseDTO> getComments(Long feedId);
}
