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
