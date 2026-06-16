package com.batis.controller;

import com.batis.pojo.*;
import com.batis.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzController {
    @Autowired
    ClazzService clazzService;

    @GetMapping("/list")
    public Result list() {
        //System.out.println("查询全部数据");
        log.info("查询全部数据");
        List<Dept> deptList = clazzService.find();
        return Result.success(deptList);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        //System.out.println("根据id删除部门:"+id);
        log.info("根据id删除班级:{}", id);
        clazzService.deleteById(id);
        return Result.success();
    }

    @PostMapping
    public Result add(@RequestBody Clazz clazz){
        //System.out.println("新增部门："+dept);
        log.info("新增部门：{}",clazz);
        clazzService.add(clazz);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result get(@PathVariable Integer id){
        //System.out.println("根据id查询部门："+id);
        log.info("根据id查询班级：{}",id);
        Clazz clazz=clazzService.get(id);
        return Result.success(clazz);
    }

    @PutMapping
    public Result  update(@RequestBody Clazz clazz){
        //System.out.println("修改部门："+dept);
        log.info("修改班级：{}",clazz);
        clazzService.update(clazz);
        return Result.success();
    }

    @GetMapping
    public Result page(ClazzQueryParam param) {
        log.info("班级分页查询: {}", param);
        PageResult<Clazz> pageResult = clazzService.page(param);
        return Result.success(pageResult);
    }
}
