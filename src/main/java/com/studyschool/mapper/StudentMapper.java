package com.studyschool.mapper;


import com.studyschool.common.StatisticsResult;
import com.studyschool.entity.Student;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentMapper {
    @Select("select id, name, score, email, create_time from student")
    List<Student> findAll();

    @Select("select id, name, score, email, create_time from student where id = #{id}")
    Student findById(Long id);

    @Update("update student set name = #{name}, score = #{score}, email = #{email} where id = #{id}")
    int update(Student student);

    @Insert("insert into student(name, score, email, create_time) values(#{name},#{score}, #{email}, #{createTime})")
    void insert(Student student);

    @Delete("delete from student where id = #{id}")
    int delete(Long id);

    @Select("select count(*) from student")
    int count();

    @Select("select id, name, score, email, create_time from student limit #{size} offset #{offset}")
    List<Student> page(@Param("offset") int offset, @Param("size") int size);

    List<Student> search(@Param("name") String name,
                         @Param("minScore") Integer minScore,
                         @Param("maxScore") Integer maxScore);

    @Select("select count(*) as total, " +
            "avg(score) as avgScore, " +
            "max(score) as maxScore, " +
            "min(score) as minScore, " +
            "sum(case when score >= 60 then 1 else 0 end) as passedCount, " +
            "SUM(CASE WHEN score >= 90 THEN 1 ELSE 0 END) AS excellentCount,"+
            "SUM(CASE WHEN score >= 80 AND score < 90 THEN 1 ELSE 0 END) AS goodCount, " +
            "SUM(CASE WHEN score >= 60 AND score < 80 THEN 1 ELSE 0 END) AS midCount, " +
            "SUM(CASE WHEN score < 60  THEN 1 ELSE 0 END) AS failCount " +
            " from student")
    StatisticsResult statistics();
}
