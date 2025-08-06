package com.example.demo.repository;

import com.example.demo.entity.Feed;
import com.example.demo.entity.Like;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LikeRepository extends JpaRepository<Like, Long> {
    long countByFeed(Feed feed);

    Optional<Like> findByFeedAndUser(Feed feed, User user);

    boolean existsByFeedAndUser(Feed feed, User user);
}
