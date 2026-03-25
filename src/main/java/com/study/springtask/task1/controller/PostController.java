package com.study.springtask.task1.controller;

import com.study.springtask.task1.dto.PostRequest;
import com.study.springtask.task1.dto.PostResponse;
import com.study.springtask.task1.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task1/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping
    public ResponseEntity<List<PostResponse>> getAllPosts() {
        // TODO: postService를 호출하고 200 OK로 응답하세요.
        // 힌트: ResponseEntity.ok(...)
        throw new UnsupportedOperationException("구현 필요");
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostResponse> getPost(@PathVariable Long id) {
        // TODO: postService를 호출하고 200 OK로 응답하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    @PostMapping
    public ResponseEntity<PostResponse> createPost(@RequestBody PostRequest request) {
        // TODO: postService를 호출하고 201 Created로 응답하세요.
        // 힌트: ResponseEntity.status(HttpStatus.CREATED).body(...)
        throw new UnsupportedOperationException("구현 필요");
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostResponse> updatePost(@PathVariable Long id, @RequestBody PostRequest request) {
        // TODO: postService를 호출하고 200 OK로 응답하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        // TODO: postService를 호출하고 204 No Content로 응답하세요.
        // 힌트: ResponseEntity.noContent().build()
        throw new UnsupportedOperationException("구현 필요");
    }
}
