package com.example.demo.service.impl;

import com.example.demo.entity.Feed;
import com.example.demo.entity.Like;
import com.example.demo.entity.User;
import com.example.demo.repository.FeedRepository;
import com.example.demo.repository.LikeRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.inter.LikeService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LikeServiceImpl implements LikeService {

    private final LikeRepository likeRepository;
    private final FeedRepository feedRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public String toggleLike(Long feedId, Long userId) {
        Feed feed = feedRepository.findById(feedId)
                .orElseThrow(() -> new EntityNotFoundException("Feed not found with ID: " + feedId));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with ID: " + userId));

        return likeRepository.findByFeedAndUser(feed, user)
                .map(like -> {
                    likeRepository.delete(like);
                    return "Unliked";
                })
                .orElseGet(() -> {
                    likeRepository.save(Like.builder().feed(feed).user(user).build());
                    return "Liked";
                });
    }

    @Override
    public long getLikeCount(Long feedId) {
        Feed feed = feedRepository.findById(feedId)
                .orElseThrow(() -> new EntityNotFoundException("Feed not found with ID: " + feedId));
        return likeRepository.countByFeed(feed);
    }

    @Override
    public boolean isLikedByUser(Long feedId, Long userId) {
        Feed feed = feedRepository.findById(feedId)
                .orElseThrow(() -> new EntityNotFoundException("Feed not found with ID: " + feedId));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with ID: " + userId));

        return likeRepository.findByFeedAndUser(feed, user).isPresent();
    }
}
