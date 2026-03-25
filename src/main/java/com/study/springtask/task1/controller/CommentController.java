package com.study.springtask.task1.controller;

import com.study.springtask.task1.dto.CommentRequest;
import com.study.springtask.task1.dto.CommentResponse;
import com.study.springtask.task1.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task1/posts")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/{postId}/comments")
    public ResponseEntity<List<CommentResponse>> getComments(@PathVariable Long postId) {
        // TODO: commentService를 호출하고 200 OK로 응답하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    @PostMapping("/{postId}/comments")
    public ResponseEntity<CommentResponse> createComment(
            @PathVariable Long postId,
            @RequestBody CommentRequest request) {
        // TODO: commentService를 호출하고 201 Created로 응답하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    @DeleteMapping("/{postId}/comments/{id}")
    public ResponseEntity<Void> deleteComment(
            @PathVariable Long postId,
            @PathVariable Long id) {
        // TODO: commentService를 호출하고 204 No Content로 응답하세요.
        throw new UnsupportedOperationException("구현 필요");
    }
}
