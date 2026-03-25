# Spring 과제 설계 문서

**날짜:** 2026-03-25
**대상:** 기초 수준 부사수 (Spring 기본 어노테이션 경험 있음)
**목표:** REST API 설계 + Controller → Service → Mapper 레이어 구조 이해

---

## 과제 구성 개요

| | Task1 (가이드형) | Task2 (자유형) |
|---|---|---|
| 목적 | 레이어 구조를 따라가며 체득 | 백지에서 스스로 재현 |
| 제공 범위 | 패키지 구조, 클래스, 메서드 시그니처 | Mapper 초기 데이터만 제공 |
| 난이도 | 입문 | 초중급 |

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
└── dto
    ├── PostRequest.java          ← 전체 제공
    ├── PostResponse.java
    ├── CommentRequest.java
    └── CommentResponse.java
```

### 제공 vs 구현 구분

| 파일 | 제공 내용 | 부사수가 채울 것 |
|------|-----------|----------------|
| `PostMapper` / `CommentMapper` | `List` 초기 데이터 + 메서드 시그니처 | 메서드 내부 로직 |
| `PostService` / `CommentService` | 메서드 시그니처 | 전체 로직 |
| `PostController` / `CommentController` | URL 매핑 어노테이션 + 메서드 시그니처 | 내부 로직 |
| DTO / Domain | 전체 제공 | 없음 |

### 초기 인메모리 데이터 (Mapper에 제공)

```java
// PostMapper.java
private final List<Post> posts = new ArrayList<>(List.of(
    new Post(1L, "첫 번째 게시글", "내용1", "작성자A"),
    new Post(2L, "두 번째 게시글", "내용2", "작성자B"),
    new Post(3L, "세 번째 게시글", "내용3", "작성자C")
));

// CommentMapper.java
private final List<Comment> comments = new ArrayList<>(List.of(
    new Comment(1L, 1L, "댓글1", "유저1"),
    new Comment(2L, 1L, "댓글2", "유저2"),
    new Comment(3L, 2L, "댓글3", "유저3")
));
```

### API 목록

#### 게시글
| Method | URL | 설명 |
|--------|-----|------|
| GET | `/posts` | 전체 게시글 조회 |
| GET | `/posts/{id}` | 단건 게시글 조회 |
| POST | `/posts` | 게시글 작성 |
| PUT | `/posts/{id}` | 게시글 수정 |
| DELETE | `/posts/{id}` | 게시글 삭제 |

#### 댓글
| Method | URL | 설명 |
|--------|-----|------|
| GET | `/posts/{postId}/comments` | 댓글 목록 조회 |
| POST | `/posts/{postId}/comments` | 댓글 작성 |
| DELETE | `/posts/{postId}/comments/{id}` | 댓글 삭제 |

---

## Task2 — 자유형 과제

### 학습 목표
Task1에서 익힌 구조를 바탕으로 스스로 설계하고 구현한다. 실력 검증 및 응용력 확인.

### 제공하는 것
- 요구사항 문서 (아래 참고)
- `PostMapper` / `CommentMapper` 초기 데이터만 제공 (Task1과 동일)
- 패키지 구조, 클래스, 메서드 시그니처는 **제공하지 않음**

### 요구사항 (부사수에게 전달)
1. 게시글 CRUD API를 구현하라.
2. 댓글 CRUD API를 구현하라.
3. 레이어는 Controller / Service / Mapper 3단계로 분리하라.
4. DB 없이 in-memory(List/Map)로 데이터를 관리하라. (초기 데이터는 제공됨)
5. README에 전체 API 목록과 요청/응답 예시를 작성하라.

### 평가 기준

| 항목 | 배점 |
|------|------|
| 레이어가 올바르게 분리되어 있는가 | 30점 |
| API가 모두 정상 동작하는가 | 30점 |
| 네이밍 및 코드 가독성 | 20점 |
| README 완성도 | 20점 |

---

## Task1 → Task2 의도

같은 도메인(게시판)을 두 번 구현하도록 설계했다.
Task1에서 구조를 **따라가며** 익히고, Task2에서 **백지에서** 재현함으로써 레이어 구조가 몸에 배도록 한다.
