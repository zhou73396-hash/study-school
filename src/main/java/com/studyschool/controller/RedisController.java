package com.studyschool.controller;


import com.studyschool.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/redis")
public class RedisController {
    @Autowired
    private StringRedisTemplate redis; //Redis操作工具

    //往Redis里面注入一个key-value
    @PostMapping("/set")
    public Result<String> set(@RequestParam String key, @RequestParam String value){
        redis.opsForValue().set(key,value); //这步操作是存，key=name，value = “张三”
        return Result.success("写入成功");
    }

    //从Redis里面读key对应的value
    @GetMapping("/get")
    public Result<String> get(@RequestParam String key){
        String value = redis.opsForValue().get(key);
        return Result.success(value);
    }
    //
}
