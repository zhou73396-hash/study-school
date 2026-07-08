package com.studyschool.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Student {
    private Long id;
    private String name;
    private Integer score;
    private String email;
    private LocalDateTime createTime;
}
