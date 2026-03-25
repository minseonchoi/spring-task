package com.study.springtask.task1.service;

import com.study.springtask.task1.dto.CommentRequest;
import com.study.springtask.task1.dto.CommentResponse;
import com.study.springtask.task1.mapper.CommentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentMapper commentMapper;

    public List<CommentResponse> getComments(Long postId) {
        // TODO: postId에 해당하는 댓글 목록을 CommentResponse 리스트로 변환하여 반환하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    public CommentResponse createComment(Long postId, CommentRequest request) {
        // TODO: 새 댓글을 생성하고 CommentResponse로 반환하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    public void deleteComment(Long postId, Long commentId) {
        // TODO: commentId로 댓글을 찾아 없으면 CommentNotFoundException(commentId)를 던지세요.
        // 그 후 댓글을 삭제하세요.
        throw new UnsupportedOperationException("구현 필요");
    }
}
