package com.studyschool.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import javax.naming.Name;

@Data
public class StudentInsertDTO {
    @NotBlank(message = "名字不能为空")
    private String name;

    @Min(value = 0,message = "分数不能小于0")
    @Max(value = 100,message = "分数不能大于100")
    private Integer score;

    @Email(message = "邮箱格式不正确")
    private String email;
}
