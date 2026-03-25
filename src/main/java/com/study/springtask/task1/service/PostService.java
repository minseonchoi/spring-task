package com.study.springtask.task1.service;

import com.study.springtask.task1.dto.PostRequest;
import com.study.springtask.task1.dto.PostResponse;
import com.study.springtask.task1.mapper.PostMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostMapper postMapper;

    public List<PostResponse> getAllPosts() {
        // TODO: 모든 게시글을 PostResponse 리스트로 변환하여 반환하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    public PostResponse getPost(Long id) {
        // TODO: id로 게시글을 찾아 PostResponse로 변환하여 반환하세요.
        // 없으면 PostNotFoundException(id)를 던지세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    public PostResponse createPost(PostRequest request) {
        // TODO: 새 게시글을 생성하고 PostResponse로 반환하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    public PostResponse updatePost(Long id, PostRequest request) {
        // TODO: 게시글을 수정하고 PostResponse로 반환하세요.
        // postMapper.update()는 Optional<Post>를 반환합니다.
        // .orElseThrow(() -> new PostNotFoundException(id)) 로 처리하세요.
        // 수정 대상: title, content 만. author는 변경하지 않습니다.
        throw new UnsupportedOperationException("구현 필요");
    }

    public void deletePost(Long id) {
        // TODO: 게시글을 삭제하세요.
        // 없으면 PostNotFoundException(id)를 던지세요.
        throw new UnsupportedOperationException("구현 필요");
    }
}
