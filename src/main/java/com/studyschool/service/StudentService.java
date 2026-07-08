package com.studyschool.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.studyschool.common.BusinessException;
import com.studyschool.common.PageResult;
import com.studyschool.common.StatisticsResult;
import com.studyschool.dto.StudentInsertDTO;
import com.studyschool.entity.Student;
import com.studyschool.mapper.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private StringRedisTemplate redis;
    @Autowired
    private ObjectMapper objectMapper;
    // ObjectMapper 是 Jackson 的 JSON 转换工具，把 Java 对象 ↔ JSON 字符串互转
    // Spring Boot 已经自动配好了，直接 @Autowired

    public List<Student> findAll(){
        return studentMapper.findAll();
    }
    public Student findById(Long id){
        //第一步，拼缓存key
        String cacheKey = "student:" + id;
        //第二步，先查Redis
        String cacheJson = redis.opsForValue().get(cacheKey);
        if(cacheJson != null){
            // Redis 有 → 把 JSON 字符串转回 Student 对象 → 直接返回（不查 MySQL）
            try {
                return objectMapper.readValue(cacheJson, Student.class);
            }
            catch (Exception e){
                //JSON 坏了就查MySQL
            }
        }
        //第三步，Redis没有查到，------> 查MySQL
        Student student = studentMapper.findById(id);
        if(student == null){
            throw new BusinessException(404,"学生不存在");
        }

        //第四步，结果塞进Redis，同时设置5分钟的过期时间
        try {
            String json = objectMapper.writeValueAsString(student);
            redis.opsForValue().set(cacheKey, json, Duration.ofMinutes(5));
        }catch (Exception e){
            //写缓存失败不妨碍MySQL读取成功
        }
        return student;
    }
    public int update(Student student){
        int rows = studentMapper.update(student);
        if(rows == 0){
            throw new BusinessException(404,"学生不存在");
        }
        redis.delete("student:" + student.getId());
        return rows;
    }
    public void insert(StudentInsertDTO dto){
        if (dto.getScore() != null && (dto.getScore() < 0 || dto.getScore() > 100)) {
            throw new BusinessException(400, "分数必须在0-100之间");
        }
        Student student = new Student();
        student.setName(dto.getName());
        student.setScore(dto.getScore());
        student.setEmail(dto.getEmail());
        studentMapper.insert(student);
    }
    public int delete(Long id){
        int rows = studentMapper.delete(id);
        if(rows == 0){
            throw new BusinessException(404,"学生不存在");
        }
        redis.delete("student:" + id);
        return rows;
    }
    public PageResult<Student> getPage(int page, int size){
        if(page < 1){
            throw new BusinessException(400, "页码不能小于1");
        }
        if(size < 1){
            throw new BusinessException(400, "每页条数不能小于1");
        }
        int offset = (page - 1) * size;
        List<Student> list = studentMapper.page(offset, size);
        int total = studentMapper.count();
        return new PageResult<>(list, total);
    }

    public List<Student> search(String name, Integer minScore, Integer maxScore){
        return studentMapper.search(name, minScore, maxScore);
    }

    public StatisticsResult statistics(){
        return studentMapper.statistics();

    }
}
