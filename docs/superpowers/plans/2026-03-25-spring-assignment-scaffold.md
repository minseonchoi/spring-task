# Spring 과제 스캐폴드 구현 계획

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** 부사수를 위한 게시판 Spring 과제 스캐폴드 파일 생성 (Task1: 가이드형, Task2: 자유형)

**Architecture:** Task1과 Task2를 각각 별도 Git 브랜치(`task1`, `task2`)로 관리한다. Task1은 패키지 구조·시그니처 전체를 제공하고 내부 로직만 빈 칸으로 두며, Task2는 Mapper 초기 데이터만 제공한다.

**Tech Stack:** Spring Boot 4.0.4, Java 21, Lombok, Gradle, in-memory List (DB 없음)

---

## 파일 구조

### Task1 브랜치 (`task1`)

```
src/main/java/com/study/springtask/
├── domain/
│   ├── Post.java                    완전 제공
│   └── Comment.java                 완전 제공
├── dto/
│   ├── PostRequest.java             완전 제공
│   ├── PostResponse.java            완전 제공
│   ├── CommentRequest.java          완전 제공
│   └── CommentResponse.java         완전 제공
├── exception/
│   ├── PostNotFoundException.java   완전 제공
│   ├── CommentNotFoundException.java 완전 제공
│   ├── ErrorResponse.java           완전 제공
│   └── GlobalExceptionHandler.java  시그니처만 제공 (내부 로직 빈 칸)
├── mapper/
│   ├── PostMapper.java              초기 데이터 + 메서드 시그니처 제공 (내부 로직 빈 칸)
│   └── CommentMapper.java           초기 데이터 + 메서드 시그니처 제공 (내부 로직 빈 칸)
├── service/
│   ├── PostService.java             메서드 시그니처만 제공 (내부 로직 빈 칸)
│   └── CommentService.java          메서드 시그니처만 제공 (내부 로직 빈 칸)
└── controller/
    ├── PostController.java          URL 매핑 + 메서드 시그니처 제공 (내부 로직 빈 칸)
    └── CommentController.java       URL 매핑 + 메서드 시그니처 제공 (내부 로직 빈 칸)
```

### Task2 브랜치 (`task2`)

```
src/main/java/com/study/springtask/
├── mapper/
│   ├── PostMapper.java              초기 데이터 + AtomicLong만 제공
│   └── CommentMapper.java           초기 데이터 + AtomicLong만 제공
```

---

## Task 1: `task1` 브랜치 생성

**Files:**
- 브랜치: `task1`

- [ ] **Step 1: task1 브랜치 생성**

```bash
git checkout -b task1
```

---

## Task 2: Domain 클래스 생성 (완전 제공)

**Files:**
- Create: `src/main/java/com/study/springtask/domain/Post.java`
- Create: `src/main/java/com/study/springtask/domain/Comment.java`

- [ ] **Step 1: Post.java 생성**

```java
// src/main/java/com/study/springtask/domain/Post.java
package com.study.springtask.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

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
// src/main/java/com/study/springtask/domain/Comment.java
package com.study.springtask.domain;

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

- [ ] **Step 3: 커밋**

```bash
git add src/main/java/com/study/springtask/domain/
git commit -m "feat: add domain classes (Post, Comment)"
```

---

## Task 3: DTO 클래스 생성 (완전 제공)

**Files:**
- Create: `src/main/java/com/study/springtask/dto/PostRequest.java`
- Create: `src/main/java/com/study/springtask/dto/PostResponse.java`
- Create: `src/main/java/com/study/springtask/dto/CommentRequest.java`
- Create: `src/main/java/com/study/springtask/dto/CommentResponse.java`

- [ ] **Step 1: PostRequest.java 생성**

```java
// src/main/java/com/study/springtask/dto/PostRequest.java
package com.study.springtask.dto;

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

- [ ] **Step 2: PostResponse.java 생성**

```java
// src/main/java/com/study/springtask/dto/PostResponse.java
package com.study.springtask.dto;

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

- [ ] **Step 3: CommentRequest.java 생성**

```java
// src/main/java/com/study/springtask/dto/CommentRequest.java
package com.study.springtask.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class CommentRequest {
    private String content;
    private String author;
    // postId는 URL 경로 변수(/posts/{postId}/comments)로 수신됩니다.
}
```

- [ ] **Step 4: CommentResponse.java 생성**

```java
// src/main/java/com/study/springtask/dto/CommentResponse.java
package com.study.springtask.dto;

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

- [ ] **Step 5: 커밋**

```bash
git add src/main/java/com/study/springtask/dto/
git commit -m "feat: add DTO classes (Post, Comment request/response)"
```

---

## Task 4: Exception 클래스 생성

**Files:**
- Create: `src/main/java/com/study/springtask/exception/PostNotFoundException.java`
- Create: `src/main/java/com/study/springtask/exception/CommentNotFoundException.java`
- Create: `src/main/java/com/study/springtask/exception/ErrorResponse.java`
- Create: `src/main/java/com/study/springtask/exception/GlobalExceptionHandler.java`

- [ ] **Step 1: PostNotFoundException.java 생성 (완전 제공)**

```java
// src/main/java/com/study/springtask/exception/PostNotFoundException.java
package com.study.springtask.exception;

public class PostNotFoundException extends RuntimeException {
    public PostNotFoundException(Long id) {
        super("게시글을 찾을 수 없습니다. id=" + id);
    }
}
```

- [ ] **Step 2: CommentNotFoundException.java 생성 (완전 제공)**

```java
// src/main/java/com/study/springtask/exception/CommentNotFoundException.java
package com.study.springtask.exception;

public class CommentNotFoundException extends RuntimeException {
    public CommentNotFoundException(Long id) {
        super("댓글을 찾을 수 없습니다. id=" + id);
    }
}
```

- [ ] **Step 3: ErrorResponse.java 생성 (완전 제공)**

```java
// src/main/java/com/study/springtask/exception/ErrorResponse.java
package com.study.springtask.exception;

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

- [ ] **Step 4: GlobalExceptionHandler.java 생성 (시그니처만 제공)**

```java
// src/main/java/com/study/springtask/exception/GlobalExceptionHandler.java
package com.study.springtask.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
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
        // code 값은 "COMMENT_NOT_FOUND" 를 사용하세요.
        throw new UnsupportedOperationException("구현 필요");
    }
}
```

- [ ] **Step 5: 커밋**

```bash
git add src/main/java/com/study/springtask/exception/
git commit -m "feat: add exception classes and GlobalExceptionHandler scaffold"
```

---

## Task 5: Mapper 스캐폴드 생성 (초기 데이터 + 시그니처)

**Files:**
- Create: `src/main/java/com/study/springtask/mapper/PostMapper.java`
- Create: `src/main/java/com/study/springtask/mapper/CommentMapper.java`

- [ ] **Step 1: PostMapper.java 생성**

```java
// src/main/java/com/study/springtask/mapper/PostMapper.java
package com.study.springtask.mapper;

import com.study.springtask.domain.Post;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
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
        throw new UnsupportedOperationException("구현 필요");
    }

    public Post save(Post post) {
        // TODO: 새 게시글을 저장하고 반환하세요.
        // 힌트: idSequence.getAndIncrement() 로 새 id를 생성하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    public Optional<Post> update(Long id, String title, String content) {
        // TODO: id에 해당하는 게시글의 title, content를 수정하고 반환하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    public boolean deleteById(Long id) {
        // TODO: id에 해당하는 게시글을 삭제하고, 성공 여부를 반환하세요.
        throw new UnsupportedOperationException("구현 필요");
    }
}
```

- [ ] **Step 2: CommentMapper.java 생성**

```java
// src/main/java/com/study/springtask/mapper/CommentMapper.java
package com.study.springtask.mapper;

import com.study.springtask.domain.Comment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class CommentMapper {

    private final AtomicLong idSequence = new AtomicLong(4); // 초기 데이터 이후 시작
    private final List<Comment> comments = new ArrayList<>(List.of(
            new Comment(1L, 1L, "댓글1", "유저1"),
            new Comment(2L, 1L, "댓글2", "유저2"),
            new Comment(3L, 2L, "댓글3", "유저3")
    ));

    public List<Comment> findByPostId(Long postId) {
        // TODO: postId에 해당하는 댓글 목록을 반환하세요.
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

- [ ] **Step 3: 커밋**

```bash
git add src/main/java/com/study/springtask/mapper/
git commit -m "feat: add Mapper scaffolds with initial in-memory data"
```

---

## Task 6: Service 스캐폴드 생성 (시그니처만 제공)

**Files:**
- Create: `src/main/java/com/study/springtask/service/PostService.java`
- Create: `src/main/java/com/study/springtask/service/CommentService.java`

- [ ] **Step 1: PostService.java 생성**

```java
// src/main/java/com/study/springtask/service/PostService.java
package com.study.springtask.service;

import com.study.springtask.dto.PostRequest;
import com.study.springtask.dto.PostResponse;
import com.study.springtask.mapper.PostMapper;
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
        // 없으면 PostNotFoundException을 던지세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    public PostResponse createPost(PostRequest request) {
        // TODO: 새 게시글을 생성하고 PostResponse로 반환하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    public PostResponse updatePost(Long id, PostRequest request) {
        // TODO: 게시글을 수정하고 PostResponse로 반환하세요.
        // 없으면 PostNotFoundException을 던지세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    public void deletePost(Long id) {
        // TODO: 게시글을 삭제하세요.
        // 없으면 PostNotFoundException을 던지세요.
        throw new UnsupportedOperationException("구현 필요");
    }
}
```

- [ ] **Step 2: CommentService.java 생성**

```java
// src/main/java/com/study/springtask/service/CommentService.java
package com.study.springtask.service;

import com.study.springtask.dto.CommentRequest;
import com.study.springtask.dto.CommentResponse;
import com.study.springtask.mapper.CommentMapper;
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
        // TODO: 댓글을 삭제하세요.
        // 없으면 CommentNotFoundException을 던지세요.
        throw new UnsupportedOperationException("구현 필요");
    }
}
```

- [ ] **Step 3: 커밋**

```bash
git add src/main/java/com/study/springtask/service/
git commit -m "feat: add Service scaffolds with method signatures"
```

---

## Task 7: Controller 스캐폴드 생성 (URL 매핑 + 시그니처)

**Files:**
- Create: `src/main/java/com/study/springtask/controller/PostController.java`
- Create: `src/main/java/com/study/springtask/controller/CommentController.java`

- [ ] **Step 1: PostController.java 생성**

```java
// src/main/java/com/study/springtask/controller/PostController.java
package com.study.springtask.controller;

import com.study.springtask.dto.PostRequest;
import com.study.springtask.dto.PostResponse;
import com.study.springtask.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping
    public ResponseEntity<List<PostResponse>> getAllPosts() {
        // TODO: postService를 호출하고 200 OK로 응답하세요.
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
        throw new UnsupportedOperationException("구현 필요");
    }
}
```

- [ ] **Step 2: CommentController.java 생성**

```java
// src/main/java/com/study/springtask/controller/CommentController.java
package com.study.springtask.controller;

import com.study.springtask.dto.CommentRequest;
import com.study.springtask.dto.CommentResponse;
import com.study.springtask.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts/{postId}/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping
    public ResponseEntity<List<CommentResponse>> getComments(@PathVariable Long postId) {
        // TODO: commentService를 호출하고 200 OK로 응답하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    @PostMapping
    public ResponseEntity<CommentResponse> createComment(
            @PathVariable Long postId,
            @RequestBody CommentRequest request) {
        // TODO: commentService를 호출하고 201 Created로 응답하세요.
        throw new UnsupportedOperationException("구현 필요");
    }

    @DeleteMapping("/{commentId}")
    public ResponseEntity<Void> deleteComment(
            @PathVariable Long postId,
            @PathVariable Long commentId) {
        // TODO: commentService를 호출하고 204 No Content로 응답하세요.
        throw new UnsupportedOperationException("구현 필요");
    }
}
```

- [ ] **Step 3: 빌드 확인 (컴파일 오류 없는지)**

```bash
./gradlew compileJava
```
Expected: BUILD SUCCESSFUL

- [ ] **Step 4: Task1 커밋 및 README 작성**

```java
// README-TASK1.md 에 작성 (프로젝트 루트, 아래 내용)
```

```markdown
# Task1 — 게시판 API 구현 (가이드형)

## 과제 목표
Controller → Service → Mapper 레이어 구조를 이해하고,
각 레이어의 역할에 맞게 코드를 완성하세요.

## 해야 할 일
모든 `// TODO: 구현하세요.` 주석을 찾아 구현하세요.
`throw new UnsupportedOperationException("구현 필요");` 를 실제 코드로 교체하면 됩니다.

## API 목록

### 게시글
| Method | URL | 설명 | 응답 코드 |
|--------|-----|------|-----------|
| GET | /posts | 전체 게시글 조회 | 200 |
| GET | /posts/{id} | 단건 게시글 조회 | 200 |
| POST | /posts | 게시글 작성 | 201 |
| PUT | /posts/{id} | 게시글 수정 | 200 |
| DELETE | /posts/{id} | 게시글 삭제 | 204 |

### 댓글
| Method | URL | 설명 | 응답 코드 |
|--------|-----|------|-----------|
| GET | /posts/{postId}/comments | 댓글 목록 | 200 |
| POST | /posts/{postId}/comments | 댓글 작성 | 201 |
| DELETE | /posts/{postId}/comments/{id} | 댓글 삭제 | 204 |

## 에러 처리
- 존재하지 않는 게시글/댓글 요청 시 404 에러를 반환해야 합니다.
- GlobalExceptionHandler의 TODO를 구현하세요.

## 실행 방법
```bash
./gradlew bootRun
```
서버 기본 포트: 8080
```

```bash
git add src/
git commit -m "feat: complete task1 scaffold with all skeletons and README"
```

---

## Task 8: `task2` 브랜치 생성 및 스캐폴드

**Files:**
- 브랜치: `task2` (master 기반)
- Create: `src/main/java/com/study/springtask/mapper/PostMapper.java`
- Create: `src/main/java/com/study/springtask/mapper/CommentMapper.java`

- [ ] **Step 1: master로 돌아가서 task2 브랜치 생성**

```bash
git checkout master
git checkout -b task2
```

- [ ] **Step 2: Task2용 PostMapper.java 생성 (초기 데이터만)**

```java
// src/main/java/com/study/springtask/mapper/PostMapper.java
package com.study.springtask.mapper;

import com.study.springtask.domain.Post;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PostMapper {

    private final AtomicLong idSequence = new AtomicLong(4); // 초기 데이터 이후 시작
    private final List<Post> posts = new ArrayList<>(List.of(
            new Post(1L, "첫 번째 게시글", "내용1", "작성자A"),
            new Post(2L, "두 번째 게시글", "내용2", "작성자B"),
            new Post(3L, "세 번째 게시글", "내용3", "작성자C")
    ));

    // 여기서부터 직접 설계하세요.
}
```

- [ ] **Step 3: Task2용 CommentMapper.java 생성 (초기 데이터만)**

```java
// src/main/java/com/study/springtask/mapper/CommentMapper.java
package com.study.springtask.mapper;

import com.study.springtask.domain.Comment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CommentMapper {

    private final AtomicLong idSequence = new AtomicLong(4); // 초기 데이터 이후 시작
    private final List<Comment> comments = new ArrayList<>(List.of(
            new Comment(1L, 1L, "댓글1", "유저1"),
            new Comment(2L, 1L, "댓글2", "유저2"),
            new Comment(3L, 2L, "댓글3", "유저3")
    ));

    // 여기서부터 직접 설계하세요.
}
```

- [ ] **Step 4: Task2 README 작성**

```markdown
# Task2 — 게시판 API 구현 (자유형)

## 과제 목표
Task1에서 익힌 레이어 구조를 백지에서 스스로 재현하세요.
Task1 코드를 보지 않고 처음부터 다시 만들어 보세요.

## 요구사항
1. 게시글 CRUD API를 구현하라.
2. 댓글 CRD API를 구현하라 (댓글 수정은 제외).
3. 레이어는 Controller / Service / Mapper 3단계로 분리하라.
4. 존재하지 않는 리소스 요청 시 404 상태 코드와 에러 메시지를 반환하라.
5. 이 README에 전체 API 목록과 요청/응답 예시를 작성하라.

## 제공되는 것
- `PostMapper.java` / `CommentMapper.java` — 초기 데이터와 AtomicLong만 제공
- 나머지는 모두 직접 설계하고 구현하세요.

## 평가 기준
| 항목 | 배점 |
|------|------|
| 레이어가 올바르게 분리되어 있는가 | 30점 |
| API가 모두 정상 동작하는가 | 25점 |
| 에러 응답이 404 + 메시지 형식을 갖추었는가 | 10점 |
| 네이밍 및 코드 가독성 | 15점 |
| README 완성도 | 20점 |

## 실행 방법
```bash
./gradlew bootRun
```
```

- [ ] **Step 5: domain 클래스 복사 후 커밋**

Task2에서도 `Post.java`, `Comment.java`는 필요하므로 domain 패키지를 생성합니다.

```java
// Post.java, Comment.java — Task1과 동일하게 생성
```

```bash
git add src/
git commit -m "feat: add task2 scaffold with initial data only"
```

---

## 완료 기준

- [ ] `task1` 브랜치: 모든 TODO 주석이 달린 스캐폴드 파일이 존재하고 `./gradlew compileJava` 성공
- [ ] `task2` 브랜치: Mapper 초기 데이터만 존재하고 나머지 구조는 없음
- [ ] 각 브랜치에 README 파일 존재