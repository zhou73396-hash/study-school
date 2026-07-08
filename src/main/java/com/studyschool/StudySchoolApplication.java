package com.studyschool;

import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.studyschool.mapper")
public class StudySchoolApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudySchoolApplication.class, args);
    }
}
