package com.example.demo.service.inter;

public interface LikeService {

    String toggleLike(Long feedId, Long userId);

    long getLikeCount(Long feedId);

    boolean isLikedByUser(Long feedId, Long userId);
}
