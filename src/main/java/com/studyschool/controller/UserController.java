package com.studyschool.controller;


import com.studyschool.common.Result;
import com.studyschool.entity.User;
import com.studyschool.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name= "用户认证")
@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Result<Void> insert(@RequestBody User user){
        userService.insert(user);
        return Result.success();
    }
    @PostMapping("/login")
    public Result<String> isExistUsername(@RequestBody User user){
        String token = userService.findByUsername(user);
        return Result.success(token);
    }

}
