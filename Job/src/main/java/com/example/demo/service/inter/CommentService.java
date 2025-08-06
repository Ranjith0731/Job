package com.example.demo.service.inter;

import com.example.demo.dto.request.CommentRequestDTO;
import com.example.demo.dto.response.CommentResponseDTO;

import java.util.List;

public interface CommentService {

    CommentResponseDTO addComment(CommentRequestDTO commentDTO);

    List<CommentResponseDTO> getCommentsByFeedId(Long feedId);
}
