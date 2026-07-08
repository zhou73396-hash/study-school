package com.studyschool.service;

import com.studyschool.common.BusinessException;
import com.studyschool.dto.StudentInsertDTO;
import com.studyschool.mapper.StudentMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)  // 告诉JUnit，用Mockito
public class StudentServiceTest {
    @Mock
    private StudentMapper studentMapper;  //2.假的Mapper（不查数据库）

    @InjectMocks
    private StudentService studentService;  //3.把假Mapper注入到真实 Service

    @Test  //这是一个测试方式
    void testInsertSuccess(){
        //准备一个合法 DTO
        StudentInsertDTO dto = new StudentInsertDTO();
        dto.setName("测试学生");
        dto.setScore(85);
        dto.setEmail("test@qq.comm");

        //执行,调 insert
        studentService.insert(dto);

        //验证，没抛异常那个算通过
    }
    @Test
    void testInsertValid(){
        //准备测试分数超出范围
        StudentInsertDTO dto = new StudentInsertDTO();
        dto.setName("testStudent");
        dto.setScore(159);
        dto.setEmail("test@qq.com");

        //执行 + 验证 ：应该抛BusinessException
        assertThrows(BusinessException.class, () -> {
            studentService.insert(dto);
                }
        );
    }
}
