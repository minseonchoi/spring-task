package com.study.springtask.task1.mapper;

import com.study.springtask.task1.domain.Comment;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class CommentMapper {

    private final AtomicLong idSequence = new AtomicLong(4);
    private final List<Comment> comments = new ArrayList<>(List.of(
            new Comment(1L, 1L, "댓글1", "유저1"),
            new Comment(2L, 1L, "댓글2", "유저2"),
            new Comment(3L, 2L, "댓글3", "유저3")
    ));

    public List<Comment> findByPostId(Long postId) {
        // TODO: postId에 해당하는 댓글 목록을 반환하세요.
        // 힌트: comments.stream().filter(c -> ...).toList()
        throw new UnsupportedOperationException("구현 필요");
    }

    public Optional<Comment> findById(Long id) {
        // TODO: id에 해당하는 댓글을 Optional로 반환하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    public Comment save(Comment comment) {
        // TODO: 새 댓글을 저장하고 반환하세요.
        // 힌트: idSequence.getAndIncrement() 로 새 id를 생성하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    public boolean deleteById(Long id) {
        // TODO: id에 해당하는 댓글을 삭제하고, 성공 여부를 반환하세요.
        throw new UnsupportedOperationException("구현 필요");
    }
}
