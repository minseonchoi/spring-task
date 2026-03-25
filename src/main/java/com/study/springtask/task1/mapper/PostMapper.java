package com.study.springtask.task1.mapper;

import com.study.springtask.task1.domain.Post;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class PostMapper {

    private final AtomicLong idSequence = new AtomicLong(4); // 초기 데이터 이후 시작
    private final List<Post> posts = new ArrayList<>(List.of(
            new Post(1L, "첫 번째 게시글", "내용1", "작성자A"),
            new Post(2L, "두 번째 게시글", "내용2", "작성자B"),
            new Post(3L, "세 번째 게시글", "내용3", "작성자C")
    ));

    public List<Post> findAll() {
        // TODO: 모든 게시글을 반환하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    public Optional<Post> findById(Long id) {
        // TODO: id에 해당하는 게시글을 Optional로 반환하세요.
        // 힌트: posts.stream().filter(p -> ...).findFirst()
        throw new UnsupportedOperationException("구현 필요");
    }

    public Post save(Post post) {
        // TODO: 새 게시글을 저장하고 반환하세요.
        // 힌트: idSequence.getAndIncrement() 로 새 id를 생성하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    public Optional<Post> update(Long id, String title, String content) {
        // TODO: id에 해당하는 게시글의 title, content를 수정하고 반환하세요.
        // 힌트: Post는 불변 객체입니다. 기존 Post를 제거하고 새 Post(id, title, content, 기존 author)를 추가하세요.
        // author는 수정 대상이 아닙니다.
        throw new UnsupportedOperationException("구현 필요");
    }

    public boolean deleteById(Long id) {
        // TODO: id에 해당하는 게시글을 삭제하고, 성공 여부를 반환하세요.
        throw new UnsupportedOperationException("구현 필요");
    }
}
