# Spring Task Scaffold Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** master 브랜치 단일 프로젝트에 task1(게시판 가이드형)과 task2(일정관리 자율형) 스캐폴드를 패키지로 분리하여 생성한다.

**Architecture:** `com.study.springtask.task1.*`과 `com.study.springtask.task2.*`로 패키지 분리. task1은 완성 코드 + TODO 뼈대, task2는 README-TASK2.md + Application만 제공. DB 없이 in-memory List 저장.

**URL 접두사 정책 (의도적 설계):** 같은 Spring Boot 앱에서 두 과제가 공존하므로 URL 충돌을 막기 위해 접두사를 부여한다.
- task1: `/task1/posts`, `/task1/posts/{id}/comments`
- task2: `/todos` (접두사 없음 — task2는 별도 Controller를 직접 작성)

**Tech Stack:** Spring Boot 4.0.4, Java 21, Gradle, Lombok

---

## 파일 구조

```
src/main/java/com/study/springtask/
├── SpringTaskApplication.java          (기존)
├── task1/
│   ├── domain/
│   │   ├── Post.java                   (완성 제공)
│   │   └── Comment.java                (완성 제공)
│   ├── dto/
│   │   ├── PostRequest.java            (완성 제공)
│   │   ├── PostResponse.java           (완성 제공)
│   │   ├── CommentRequest.java         (완성 제공)
│   │   └── CommentResponse.java        (완성 제공)
│   ├── exception/
│   │   ├── PostNotFoundException.java  (완성 제공)
│   │   ├── CommentNotFoundException.java (완성 제공)
│   │   ├── ErrorResponse.java          (완성 제공)
│   │   └── GlobalExceptionHandler.java (TODO)
│   ├── mapper/
│   │   ├── PostMapper.java             (TODO - mock 데이터 포함)
│   │   └── CommentMapper.java          (TODO - mock 데이터 포함)
│   ├── service/
│   │   ├── PostService.java            (TODO)
│   │   └── CommentService.java         (TODO)
│   └── controller/
│       ├── PostController.java         (TODO)
│       └── CommentController.java      (TODO)
└── task2/
    └── (비어있음 — 부사수가 직접 생성)

README-TASK1.md
README-TASK2.md
```

---

## Task 1: task1 도메인·DTO 완성 파일 생성

**Files:**
- Create: `src/main/java/com/study/springtask/task1/domain/Post.java`
- Create: `src/main/java/com/study/springtask/task1/domain/Comment.java`
- Create: `src/main/java/com/study/springtask/task1/dto/PostRequest.java`
- Create: `src/main/java/com/study/springtask/task1/dto/PostResponse.java`
- Create: `src/main/java/com/study/springtask/task1/dto/CommentRequest.java`
- Create: `src/main/java/com/study/springtask/task1/dto/CommentResponse.java`

- [ ] **Step 1: Post.java 생성**

```java
// src/main/java/com/study/springtask/task1/domain/Post.java
package com.study.springtask.task1.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

// 학습 목적 단순화: 실제 프로젝트에서는 원시값을 Value Object로 감싸야 합니다.
@AllArgsConstructor
@Getter
public class Post {
    private Long id;
    private String title;
    private String content;
    private String author;
}
```

- [ ] **Step 2: Comment.java 생성**

```java
// src/main/java/com/study/springtask/task1/domain/Comment.java
package com.study.springtask.task1.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Comment {
    private Long id;
    private Long postId;
    private String content;
    private String author;
}
```

- [ ] **Step 3: DTO 4개 생성**

```java
// PostRequest.java
package com.study.springtask.task1.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class PostRequest {
    private String title;
    private String content;
    private String author;
}
```

```java
// PostResponse.java
package com.study.springtask.task1.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class PostResponse {
    private Long id;
    private String title;
    private String content;
    private String author;
}
```

```java
// CommentRequest.java
package com.study.springtask.task1.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class CommentRequest {
    private String content;
    private String author;
}
```

```java
// CommentResponse.java
package com.study.springtask.task1.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CommentResponse {
    private Long id;
    private Long postId;
    private String content;
    private String author;
}
```

- [ ] **Step 4: 빌드 확인**

```bash
./gradlew compileJava
```
Expected: BUILD SUCCESSFUL

- [ ] **Step 5: 커밋**

```bash
git add src/main/java/com/study/springtask/task1/domain/ \
        src/main/java/com/study/springtask/task1/dto/
git commit -m "feat(task1): add domain and DTO classes"
```

---

## Task 2: task1 예외 클래스 생성

**Files:**
- Create: `src/main/java/com/study/springtask/task1/exception/PostNotFoundException.java`
- Create: `src/main/java/com/study/springtask/task1/exception/CommentNotFoundException.java`
- Create: `src/main/java/com/study/springtask/task1/exception/ErrorResponse.java`
- Create: `src/main/java/com/study/springtask/task1/exception/GlobalExceptionHandler.java`

- [ ] **Step 1: PostNotFoundException.java 생성**

```java
package com.study.springtask.task1.exception;

public class PostNotFoundException extends RuntimeException {
    public PostNotFoundException(Long id) {
        super("해당 게시글을 찾을 수 없습니다. id=" + id);
    }
}
```

- [ ] **Step 2: CommentNotFoundException.java 생성**

```java
package com.study.springtask.task1.exception;

public class CommentNotFoundException extends RuntimeException {
    public CommentNotFoundException(Long id) {
        super("해당 댓글을 찾을 수 없습니다. id=" + id);
    }
}
```

- [ ] **Step 3: ErrorResponse.java 생성**

```java
package com.study.springtask.task1.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ErrorResponse {
    private int status;
    private String code;
    private String message;
}
```

- [ ] **Step 4: GlobalExceptionHandler.java 생성 (TODO)**

```java
package com.study.springtask.task1.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice("com.study.springtask.task1")
public class GlobalExceptionHandler {

    @ExceptionHandler(PostNotFoundException.class)
    public ResponseEntity<ErrorResponse> handlePostNotFound(PostNotFoundException e) {
        // TODO: 구현하세요.
        // 힌트: ResponseEntity.status(HttpStatus.NOT_FOUND).body(...) 를 사용하세요.
        // code 값은 "POST_NOT_FOUND" 를 사용하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    @ExceptionHandler(CommentNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCommentNotFound(CommentNotFoundException e) {
        // TODO: 구현하세요.
        // 힌트: ResponseEntity.status(HttpStatus.NOT_FOUND).body(...) 를 사용하세요.
        // code 값은 "COMMENT_NOT_FOUND" 를 사용하세요.
        throw new UnsupportedOperationException("구현 필요");
    }
}
```

> **중요:** `@RestControllerAdvice("com.study.springtask.task1")` — basePackages를 지정하여 task2의 핸들러와 충돌하지 않도록 한다.

- [ ] **Step 5: 빌드 확인**

```bash
./gradlew compileJava
```
Expected: BUILD SUCCESSFUL

- [ ] **Step 6: 커밋**

```bash
git add src/main/java/com/study/springtask/task1/exception/
git commit -m "feat(task1): add exception classes and GlobalExceptionHandler scaffold"
```

---

## Task 3: task1 Mapper 스캐폴드 생성

**Files:**
- Create: `src/main/java/com/study/springtask/task1/mapper/PostMapper.java`
- Create: `src/main/java/com/study/springtask/task1/mapper/CommentMapper.java`

- [ ] **Step 1: PostMapper.java 생성 (TODO)**

```java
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
```

- [ ] **Step 2: CommentMapper.java 생성 (TODO)**

```java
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
```

- [ ] **Step 3: 빌드 확인**

```bash
./gradlew compileJava
```
Expected: BUILD SUCCESSFUL

- [ ] **Step 4: 커밋**

```bash
git add src/main/java/com/study/springtask/task1/mapper/
git commit -m "feat(task1): add PostMapper and CommentMapper scaffolds with mock data"
```

---

## Task 4: task1 Service 스캐폴드 생성

**Files:**
- Create: `src/main/java/com/study/springtask/task1/service/PostService.java`
- Create: `src/main/java/com/study/springtask/task1/service/CommentService.java`

- [ ] **Step 1: PostService.java 생성 (TODO)**

```java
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
```

- [ ] **Step 2: CommentService.java 생성 (TODO)**

```java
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
```

- [ ] **Step 3: 빌드 확인**

```bash
./gradlew compileJava
```
Expected: BUILD SUCCESSFUL

- [ ] **Step 4: 커밋**

```bash
git add src/main/java/com/study/springtask/task1/service/
git commit -m "feat(task1): add PostService and CommentService scaffolds"
```

---

## Task 5: task1 Controller 스캐폴드 생성

**Files:**
- Create: `src/main/java/com/study/springtask/task1/controller/PostController.java`
- Create: `src/main/java/com/study/springtask/task1/controller/CommentController.java`

- [ ] **Step 1: PostController.java 생성 (TODO)**

```java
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
```

- [ ] **Step 2: CommentController.java 생성 (TODO)**

```java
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
```

- [ ] **Step 3: 빌드 확인**

```bash
./gradlew compileJava
```
Expected: BUILD SUCCESSFUL

- [ ] **Step 4: 커밋**

```bash
git add src/main/java/com/study/springtask/task1/controller/
git commit -m "feat(task1): add PostController and CommentController scaffolds"
```

---

## Task 6: README-TASK1.md 작성

**Files:**
- Create: `README-TASK1.md`

- [ ] **Step 1: README-TASK1.md 작성 (아래 내용 그대로 생성)**

```markdown
# Task1 — 게시판 API 구현 (가이드형)

> 이 과제는 학습 목적 단순화 코드입니다. 일부 원칙(Wrap All Primitives 등)은 의도적으로 완화 적용되어 있습니다.

## 과제 목표
`Controller → Service → Mapper` 레이어 구조를 이해하고,
각 레이어의 역할에 맞게 코드를 완성하세요.

## 해야 할 일
모든 `// TODO: 구현하세요.` 주석을 찾아 구현하세요.
`throw new UnsupportedOperationException("구현 필요");` 를 실제 코드로 교체하면 됩니다.

## API 목록

### 게시글 (base: `/task1/posts`)
| Method | URL | 설명 | 응답 코드 |
|--------|-----|------|-----------|
| GET | /task1/posts | 전체 게시글 조회 | 200 |
| GET | /task1/posts/{id} | 단건 게시글 조회 | 200 |
| POST | /task1/posts | 게시글 작성 | 201 |
| PUT | /task1/posts/{id} | 게시글 수정 | 200 |
| DELETE | /task1/posts/{id} | 게시글 삭제 | 204 |

### 댓글
| Method | URL | 설명 | 응답 코드 |
|--------|-----|------|-----------|
| GET | /task1/posts/{postId}/comments | 댓글 목록 | 200 |
| POST | /task1/posts/{postId}/comments | 댓글 작성 | 201 |
| DELETE | /task1/posts/{postId}/comments/{id} | 댓글 삭제 | 204 |

## 에러 처리
존재하지 않는 게시글/댓글 요청 시 아래 형식으로 404를 반환해야 합니다.
```json
{
  "status": 404,
  "code": "POST_NOT_FOUND",
  "message": "해당 게시글을 찾을 수 없습니다. id=99"
}
```
`GlobalExceptionHandler`의 TODO를 구현하세요.

## 구현 힌트
- `Post` / `Comment` 객체는 불변(Immutable)입니다. 수정 시 기존 객체를 제거하고 새 객체를 생성하여 리스트에 추가하세요.
- 새 게시글/댓글 저장 시 `idSequence.getAndIncrement()`로 새 id를 생성하세요.
- `postMapper.update()`는 `Optional<Post>`를 반환합니다. `.orElseThrow()`로 처리하세요.
- Stream API: `list.stream().filter(x -> x.getId().equals(id)).findFirst()`

## 실행 방법
```bash
./gradlew bootRun
```
서버 기본 포트: 8080
```

- [ ] **Step 2: 커밋**

```bash
git add README-TASK1.md
git commit -m "docs(task1): add README-TASK1.md"
```

---

## Task 7: task2 패키지 + README-TASK2.md 작성

**Files:**
- Create: `src/main/java/com/study/springtask/task2/.gitkeep`
- Create: `README-TASK2.md`

- [ ] **Step 1: task2 패키지 placeholder 생성**

```bash
mkdir -p src/main/java/com/study/springtask/task2
touch src/main/java/com/study/springtask/task2/.gitkeep
```

- [ ] **Step 2: README-TASK2.md 작성 (아래 내용 그대로 생성)**

```markdown
# Task2 — 일정관리 API 구현 (자율형)

> 이 과제는 뼈대 코드 없이 처음부터 직접 구현하는 과제입니다.
> 아래 요구사항만 보고 모든 클래스를 직접 설계하고 작성하세요.

## 과제 목표
`Controller → Service → Mapper` 레이어를 **직접 설계하고 구현**하세요.
파일 생성부터 로직 구현까지 모두 직접 합니다.

## API 목록 (base: `/todos`)
| Method | URL | 설명 | 응답 코드 |
|--------|-----|------|-----------|
| GET | /todos | 전체 조회 | 200 |
| GET | /todos/{id} | 단건 조회 | 200 |
| POST | /todos | 할일 생성 | 201 |
| PUT | /todos/{id} | 할일 수정 | 200 |
| PATCH | /todos/{id}/complete | 완료 처리 | 200 |
| DELETE | /todos/{id} | 삭제 | 204 |

## 도메인 필드
**Todo:** `id(Long)`, `title(String)`, `description(String)`, `completed(boolean)`, `author(String)`

## DTO 필드
- **TodoRequest:** `title`, `description`, `author`
- **TodoResponse:** `id`, `title`, `description`, `completed`, `author`

## 에러 처리 규칙
- 존재하지 않는 Todo 요청 시 404 반환
- `TodoNotFoundException`은 직접 만드세요.
- 에러 응답 형식:
```json
{
  "status": 404,
  "code": "TODO_NOT_FOUND",
  "message": "해당 할일을 찾을 수 없습니다. id=99"
}
```

## Mock 데이터 (Mapper 초기화 예시)
```java
new Todo(1L, "스프링 공부", "Controller 실습", false, "홍길동")
new Todo(2L, "운동하기", "헬스장 1시간", false, "홍길동")
new Todo(3L, "독서", "클린코드 3장", true, "홍길동")
```

## 직접 생성할 파일 목록
패키지: `com.study.springtask.task2`
```
task2/domain/Todo.java
task2/dto/TodoRequest.java
task2/dto/TodoResponse.java
task2/mapper/TodoMapper.java
task2/service/TodoService.java
task2/controller/TodoController.java
task2/exception/TodoNotFoundException.java
task2/exception/ErrorResponse.java
task2/exception/GlobalExceptionHandler.java
```

## 실행 방법
```bash
./gradlew bootRun
```
서버 기본 포트: 8080
```

- [ ] **Step 3: 커밋**

```bash
git add src/main/java/com/study/springtask/task2/.gitkeep README-TASK2.md
git commit -m "feat(task2): add task2 package placeholder and README-TASK2.md"
```

---

## Task 8: 최종 빌드 확인

- [ ] **Step 1: 전체 빌드**

```bash
./gradlew build
```
Expected: BUILD SUCCESSFUL (테스트 없으므로 컴파일만)

- [ ] **Step 2: 앱 기동 확인 (수동)**

```bash
./gradlew bootRun
```
서버 시작 로그에서 `Started SpringTaskApplication` 메시지를 확인하세요.
별도 터미널에서: `curl http://localhost:8080/task1/posts`
Expected: 에러 응답 (UnsupportedOperationException) — TODO가 아직 구현 안 됐으므로 정상.
서버 기동 자체가 성공하면 스캐폴드 완성.
빌드 실패 시 즉시 중단하고 오류를 확인하세요.

- [ ] **Step 3: 최종 커밋 (필요 시)**

```bash
git status
```
