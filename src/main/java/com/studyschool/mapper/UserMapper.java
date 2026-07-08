package com.studyschool.mapper;

import com.studyschool.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {
    @Insert("insert into users(username, password, create_time) values(#{username}, #{password}, #{createTime})")
    void insert(User user);
    @Select("select id, username, password, create_time from users where username = #{username}")
    User findByUsername(String username);
}
