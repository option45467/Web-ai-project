package com.batis.controller;

import com.batis.pojo.Result;
import com.batis.utils.AliOssUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {
    /* @PostMapping("/upload")
     public Result upload(String name, Integer age, MultipartFile file) throws IOException {
     log.info("接收参数：{}，{}，{}",name,age,file);
     String originalFilename= file.getOriginalFilename();
     String extension=originalFilename.substring(originalFilename.lastIndexOf("."));
     String newFileName= UUID.randomUUID().toString()+extension;
     file.transferTo(new File("D:/tubiao/"+newFileName));
     return Result.success();*/
    @Autowired
    private AliOssUtil aliOssUtil;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws IOException {
        log.info("文件上传：{}", file.getOriginalFilename());
        String url = aliOssUtil.uploadFile(file, "images/avatar/");
        return Result.success(url);
    }
}
