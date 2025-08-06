package com.example.demo.repository;

import com.example.demo.entity.Comment;
import com.example.demo.entity.Feed;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Find all comments by Feed entity
    List<Comment> findByFeed(Feed feed);

    // Find all comments by Feed ID
    List<Comment> findByFeedId(Long feedId);
}
