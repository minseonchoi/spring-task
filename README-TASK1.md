# Task1 — 게시판 API 구현 (가이드형)

> 이 과제는 학습 목적 단순화 코드입니다. 일부 원칙(Wrap All Primitives 등)은 의도적으로 완화 적용되어 있습니다.

## 과제 목표
`Controller → Service → Mapper` 레이어 구조를 이해하고,
각 레이어의 역할에 맞게 코드를 완성하세요.

## 해야 할 일
모든 `// TODO` 주석을 찾아 구현하세요.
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
