package com.studyschool.service;

import com.studyschool.common.BusinessException;
import com.studyschool.entity.User;
import com.studyschool.mapper.UserMapper;
import com.studyschool.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;
    public String findByUsername(User user){
        User loginuser = userMapper.findByUsername(user.getUsername());
        if(loginuser == null){
            throw new BusinessException(404,"用户不存在");
        }
        if(!passwordEncoder.matches(user.getPassword(), loginuser.getPassword())) {
            throw new BusinessException(400, "密码不对");
        }
        return jwtUtil.generateToken(user.getUsername());
    }
    public void insert(User user){
        if(user.getUsername() == null || user.getUsername().trim().isEmpty()){
            throw new BusinessException(400,"用户名不能为空");
        }
        if(user.getPassword() == null || user.getPassword().isEmpty()){
            throw new BusinessException(400,"密码不能为空");
        }
        User existUser = userMapper.findByUsername(user.getUsername());
        if(existUser != null){
            throw new BusinessException(409,"用户名已存在");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userMapper.insert(user);
    }
}
