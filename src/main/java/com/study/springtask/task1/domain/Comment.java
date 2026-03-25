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
