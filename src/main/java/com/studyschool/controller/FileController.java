package com.studyschool.controller;

import com.studyschool.common.Result;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;


@Tag(name = "文件上传")
@RestController
@RequestMapping("/files")
public class FileController {
    @Value("${file.upload-dir}")
    private String uploadDir;

    @PostMapping("/upload")
    public Result<String> upload(@RequestParam("file") MultipartFile file){
        //第一步判空
        if(file.isEmpty()){
            return Result.error(400,"文件不能为空");
        }
        //第二步添加白名单
        List<String> allowedTypes = List.of("jpg", "png", "pdf", "gif");
        if(!allowedTypes.contains(file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".") + 1).toLowerCase())){
            return Result.error(400,"不支持的文件类型，只允许 jpg/png/pdf/gif");
        }

        //第二步生成文件名
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        //第三步存到本地upload目录
        File dest = new File(uploadDir, fileName);
        dest.getParentFile().mkdirs(); //目录不存在就创建一个
        try {
            file.transferTo(dest);
        }catch (IOException e){
            return Result.error(500,"文件保存失败" + e.getMessage());
        }
        //第四步返回文件路径
        return Result.success("uploads/" + fileName);
    }
}
