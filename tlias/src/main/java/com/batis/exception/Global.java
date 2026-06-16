package com.batis.exception;

import com.batis.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class Global {
    @ExceptionHandler
    public Result handle(Exception e) {
        log.error("程序出错", e);
        return Result.error("错误");
    }

    @ExceptionHandler
    public Result handleDup(DuplicateKeyException e) {
        log.error("程序出错", e);
        String message = e.getMessage();
        int i = message.indexOf("Duplicate entry");
        String err = message.substring(i);
        String[] arr = err.split(" ");
        return Result.error(arr[2] + "已存在");
    }
}
