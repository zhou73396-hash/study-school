package com.studyschool.controller;

import com.studyschool.common.PageResult;
import com.studyschool.common.Result;
import com.studyschool.common.StatisticsResult;
import com.studyschool.dto.StudentInsertDTO;
import com.studyschool.entity.Student;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.studyschool.service.StudentService;

import java.util.List;

@Validated
@Tag(name = "学生管理")
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping
    public Result<List<Student>> findAll() {
        List<Student> list = studentService.findAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<Student> findById(@PathVariable Long id) {
        return Result.success(studentService.findById(id));
    }

    @PutMapping("/{id}")
    public Result<Integer> update(@PathVariable Long id,@Valid @RequestBody Student student) {
        student.setId(id);
        return Result.success(studentService.update(student));
    }

    @PostMapping("/add")
    public Result<Void> insert(@Valid @RequestBody StudentInsertDTO dto) {
        studentService.insert(dto);
        return  Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Integer> delete(@PathVariable Long id) {
        return Result.success(studentService.delete(id));
    }

    @GetMapping("/page")
    public Result<PageResult<Student>> page(
            @Min(value = 1,message = "页码不能小于1")
            @RequestParam(defaultValue = "1") int page,
            @Min(value = 1,message = "每条页数不能小于1")
            @RequestParam(defaultValue = "10") int size
    )
    {
        return Result.success(studentService.getPage(page,size));

    }

    @GetMapping("/search")
    public Result<List<Student>> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer minScore,
            @RequestParam(required = false) Integer maxScore
    )
    {
        return Result.success(studentService.search(name, minScore, maxScore));
    }

    @GetMapping("/statistics")
    public Result<StatisticsResult> statistics(){
        return Result.success(studentService.statistics());
    }
}