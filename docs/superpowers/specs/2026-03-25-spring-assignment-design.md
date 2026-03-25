# Spring 과제 설계 문서

**날짜:** 2026-03-25
**대상:** 기초 수준 부사수 (Spring 기본 어노테이션 경험 있음)
**목표:** REST API 설계 + Controller → Service → Mapper 레이어 구조 이해

---

## 기술 스택

| 항목 | 내용 |
|------|------|
| Spring Boot | 4.0.4 |
| Java | 21 |
| Build | Gradle |
| Lombok | O |
| DB | 없음 (in-memory List) |

---

## 과제 구성 개요

| | Task1 (가이드형) | Task2 (자유형) |
|---|---|---|
| 목적 | 레이어 구조를 따라가며 체득 | 백지에서 스스로 재현 |
| 제공 범위 | 패키지 구조, 클래스, 메서드 시그니처, 초기 데이터 | Mapper 초기 데이터만 제공 |
| 난이도 | 입문 | 초중급 |

---

## 클래스 필드 정의

### Domain

```java
// Post.java
@AllArgsConstructor
@Getter
public class Post {
    private Long id;
    private String title;
    private String content;
    private String author;
}

// Comment.java
@AllArgsConstructor
@Getter
public class Comment {
    private Long id;
    private Long postId;
    private String content;
    private String author;
}
```

### DTO

```java
// PostRequest.java — 게시글 작성/수정 요청
@AllArgsConstructor
@Getter
public class PostRequest {
    private String title;
    private String content;
    private String author;
}

// PostResponse.java — 게시글 응답
@AllArgsConstructor
@Getter
public class PostResponse {
    private Long id;
    private String title;
    private String content;
    private String author;
}

// CommentRequest.java — 댓글 작성 요청
@AllArgsConstructor
@Getter
public class CommentRequest {
    private String content;
    private String author;
}

// CommentResponse.java — 댓글 응답
@AllArgsConstructor
@Getter
public class CommentResponse {
    private Long id;
    private Long postId;
    private String content;
    private String author;
}

// ErrorResponse.java — 에러 응답 (exception 패키지에 위치, 전체 제공)
@AllArgsConstructor
@Getter
public class ErrorResponse {
    private int status;
    private String code;
    private String message;
}
```

---

## 초기 인메모리 데이터 (Task1, Task2 공통 제공)

```java
// PostMapper.java
private final AtomicLong idSequence = new AtomicLong(4); // 초기 데이터 이후 시작
private final List<Post> posts = new ArrayList<>(List.of(
    new Post(1L, "첫 번째 게시글", "내용1", "작성자A"),
    new Post(2L, "두 번째 게시글", "내용2", "작성자B"),
    new Post(3L, "세 번째 게시글", "내용3", "작성자C")
));

// CommentMapper.java
private final AtomicLong idSequence = new AtomicLong(4); // 초기 데이터 이후 시작
private final List<Comment> comments = new ArrayList<>(List.of(
    new Comment(1L, 1L, "댓글1", "유저1"),
    new Comment(2L, 1L, "댓글2", "유저2"),
    new Comment(3L, 2L, "댓글3", "유저3")
));
```

---

## Task1 — 가이드형 과제

### 학습 목표
Controller → Service → Mapper 레이어 연결 구조를 직접 손으로 완성하며 체득한다.

### 제공 패키지 구조
```
com.study.springtask
├── controller
│   ├── PostController.java       ← URL 매핑 어노테이션 + 메서드 시그니처 제공
│   └── CommentController.java
├── service
│   ├── PostService.java          ← 메서드 시그니처만 제공
│   └── CommentService.java
├── mapper
│   ├── PostMapper.java           ← 초기 데이터 + 메서드 시그니처 제공
│   └── CommentMapper.java
├── domain
│   ├── Post.java                 ← 전체 제공
│   └── Comment.java
├── dto
│   ├── PostRequest.java          ← 전체 제공
│   ├── PostResponse.java
│   ├── CommentRequest.java
│   └── CommentResponse.java
└── exception
    ├── PostNotFoundException.java     ← 전체 제공
    ├── CommentNotFoundException.java  ← 전체 제공
    ├── ErrorResponse.java             ← 전체 제공
    └── GlobalExceptionHandler.java    ← 어노테이션 + 메서드 시그니처 제공
```

### 메서드 시그니처 (제공 기준)

```java
// PostService.java
List<PostResponse> getAllPosts();
PostResponse getPost(Long id);
PostResponse createPost(PostRequest request);
PostResponse updatePost(Long id, PostRequest request);
void deletePost(Long id);

// CommentService.java
List<CommentResponse> getComments(Long postId);
CommentResponse createComment(Long postId, CommentRequest request);
void deleteComment(Long postId, Long commentId);

// GlobalExceptionHandler.java (제공되는 시그니처)
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PostNotFoundException.class)
    public ResponseEntity<ErrorResponse> handlePostNotFound(PostNotFoundException e) {
        // 구현 필요
    }

    @ExceptionHandler(CommentNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCommentNotFound(CommentNotFoundException e) {
        // 구현 필요
    }
}
```

### API 목록 및 응답 스펙

#### 게시글

| Method | URL | 설명 | 응답 코드 | 응답 Body |
|--------|-----|------|-----------|-----------|
| GET | `/posts` | 전체 게시글 조회 | 200 | `List<PostResponse>` |
| GET | `/posts/{id}` | 단건 게시글 조회 | 200 | `PostResponse` |
| POST | `/posts` | 게시글 작성 | 201 | `PostResponse` (생성된 객체) |
| PUT | `/posts/{id}` | 게시글 수정 | 200 | `PostResponse` (수정된 객체) |
| DELETE | `/posts/{id}` | 게시글 삭제 | 204 | 없음 |

#### 댓글 (댓글은 수정 없이 CRD만 구현)

| Method | URL | 설명 | 응답 코드 | 응답 Body |
|--------|-----|------|-----------|-----------|
| GET | `/posts/{postId}/comments` | 댓글 목록 조회 | 200 | `List<CommentResponse>` |
| POST | `/posts/{postId}/comments` | 댓글 작성 | 201 | `CommentResponse` (생성된 객체) |
| DELETE | `/posts/{postId}/comments/{id}` | 댓글 삭제 | 204 | 없음 |

### 에러 처리 (필수)

- 존재하지 않는 게시글/댓글 조회 시 `PostNotFoundException` / `CommentNotFoundException`을 던진다.
- `GlobalExceptionHandler`(`@RestControllerAdvice`)에서 아래 형식으로 응답한다.

```json
{
  "status": 404,
  "code": "POST_NOT_FOUND",
  "message": "게시글을 찾을 수 없습니다."
}
```

---

## Task2 — 자유형 과제

### 학습 목표
Task1에서 익힌 구조를 바탕으로 스스로 설계하고 구현한다. 실력 검증 및 응용력 확인.

> **진행 방식:** Task1 코드를 보지 않고 처음부터 다시 만들어 보세요.
> Task1은 참고용이 아니라 연습이었습니다. Task2는 여러분이 그 구조를 얼마나 내면화했는지를 확인합니다.

### 제공하는 것
- 요구사항 문서 (아래 참고)
- `PostMapper` / `CommentMapper` 초기 데이터 + `AtomicLong` idSequence만 제공
- 패키지 구조, 클래스, 메서드 시그니처는 **제공하지 않음**

### 요구사항 (부사수에게 전달)

1. 게시글 CRUD API를 구현하라.
2. 댓글 CRD API를 구현하라 (댓글 수정은 제외).
3. 레이어는 Controller / Service / Mapper 3단계로 분리하라.
4. DB 없이 in-memory(List)로 데이터를 관리하라. (초기 데이터와 `AtomicLong`은 제공됨)
5. 존재하지 않는 리소스 요청 시 404 상태 코드와 에러 메시지를 포함한 응답을 반환하라.
6. README에 전체 API 목록과 요청/응답 예시를 작성하라.

### 평가 기준

| 항목 | 배점 |
|------|------|
| 레이어가 올바르게 분리되어 있는가 | 30점 |
| API가 모두 정상 동작하는가 | 25점 |
| 에러 응답이 404 + 메시지 형식을 갖추었는가 | 10점 |
| 네이밍 및 코드 가독성 | 15점 |
| README 완성도 | 20점 |

---

## Task1 → Task2 의도

같은 도메인(게시판)을 두 번 구현하도록 설계했다.
Task1에서 구조를 **따라가며** 익히고, Task2에서 **백지에서** 재현함으로써 레이어 구조가 몸에 배도록 한다.
댓글은 CRUD 중 수정(Update)을 의도적으로 제외했다 — 게시글의 PUT 구현에서 Update 패턴을 충분히 익히기 때문이다.
