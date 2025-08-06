package com.example.demo.service.impl;

import com.example.demo.dto.request.CommentRequestDTO;
import com.example.demo.dto.response.CommentResponseDTO;
import com.example.demo.entity.Comment;
import com.example.demo.entity.Feed;
import com.example.demo.entity.User;
import com.example.demo.repository.CommentRepository;
import com.example.demo.repository.FeedRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.inter.CommentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final FeedRepository feedRepository;
    private final UserRepository userRepository;

    @Override
    public CommentResponseDTO addComment(CommentRequestDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Feed feed = feedRepository.findById(dto.getFeedId())
                .orElseThrow(() -> new EntityNotFoundException("Feed not found"));

        Comment comment = mapToEntity(dto, user, feed);
        Comment savedComment = commentRepository.save(comment);
        return mapToResponseDTO(savedComment);
    }

    @Override
    public List<CommentResponseDTO> getCommentsByFeedId(Long feedId) {
        Feed feed = feedRepository.findById(feedId)
                .orElseThrow(() -> new EntityNotFoundException("Feed not found"));

        return commentRepository.findByFeed(feed).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // ----------------------------------
    // 🔽 Mapping Methods
    // ----------------------------------

    private Comment mapToEntity(CommentRequestDTO dto, User user, Feed feed) {
        return Comment.builder()
                .content(dto.getContent())
                .user(user)
                .feed(feed)
                .build();
    }

    private CommentResponseDTO mapToResponseDTO(Comment comment) {
        return CommentResponseDTO.builder()
                .id(comment.getId())
                .content(comment.getContent())
                .userName(comment.getUser().getName())
                .createdAt(comment.getCreatedAt())
                .build();
    }
}
