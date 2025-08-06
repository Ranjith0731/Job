package com.example.demo.service.impl;

import com.example.demo.dto.request.CommentRequestDTO;
import com.example.demo.dto.response.CommentResponseDTO;
import com.example.demo.dto.request.FeedRequestDTO;
import com.example.demo.dto.response.FeedResponseDTO;
import com.example.demo.entity.Comment;
import com.example.demo.entity.Feed;
import com.example.demo.entity.Like;
import com.example.demo.entity.User;
import com.example.demo.repository.CommentRepository;
import com.example.demo.repository.FeedRepository;
import com.example.demo.repository.LikeRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.inter.FeedService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class FeedServiceImpl implements FeedService {

    private final FeedRepository feedRepository;
    private final UserRepository userRepository;
    private final LikeRepository likeRepository;
    private final CommentRepository commentRepository;

    @Override
    public FeedResponseDTO createFeed(FeedRequestDTO requestDTO) {
        User user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Feed feed = mapToEntity(requestDTO, user);
        Feed savedFeed = feedRepository.save(feed);

        return mapToResponseDTO(savedFeed);
    }

    @Override
    public List<FeedResponseDTO> getAllFeeds() {
        return feedRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public FeedResponseDTO getFeedById(Long id) {
        Feed feed = feedRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Feed not found"));
        return mapToResponseDTO(feed);
    }

    @Override
    public void deleteFeed(Long id) {
        feedRepository.deleteById(id);
    }

    @Override
    public void likeFeed(Long feedId, Long userId) {
        Feed feed = feedRepository.findById(feedId)
                .orElseThrow(() -> new EntityNotFoundException("Feed not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        if (likeRepository.existsByFeedAndUser(feed, user)) return;

        Like like = Like.builder().feed(feed).user(user).build();
        likeRepository.save(like);
    }

    @Override
    public CommentResponseDTO commentOnFeed(CommentRequestDTO dto) {
        Feed feed = feedRepository.findById(dto.getFeedId())
                .orElseThrow(() -> new EntityNotFoundException("Feed not found"));
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Comment comment = Comment.builder()
                .content(dto.getContent())
                .feed(feed)
                .user(user)
                .build();

        Comment savedComment = commentRepository.save(comment);
        return mapToResponseDTO(savedComment);
    }

    @Override
    public List<CommentResponseDTO> getComments(Long feedId) {
        return commentRepository.findByFeedId(feedId)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // -------------------------
    // 🔽 Mapping Methods
    // -------------------------

    private Feed mapToEntity(FeedRequestDTO dto, User user) {
        return Feed.builder()
                .content(dto.getContent())
                .imageUrl(dto.getImageUrl())
                .videoUrl(dto.getVideoUrl())
                .user(user)
                .build();
    }

    private FeedResponseDTO mapToResponseDTO(Feed feed) {
        return FeedResponseDTO.builder()
                .id(feed.getId())
                .content(feed.getContent())
                .imageUrl(feed.getImageUrl())
                .videoUrl(feed.getVideoUrl())
                .userName(feed.getUser().getName())
                .userEmail(feed.getUser().getEmail())
                .createdAt(feed.getCreatedAt())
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
