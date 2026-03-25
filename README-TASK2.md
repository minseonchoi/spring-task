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
