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
