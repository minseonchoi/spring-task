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
