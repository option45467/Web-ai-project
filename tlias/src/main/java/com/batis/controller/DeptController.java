package com.batis.controller;

import com.batis.pojo.Dept;
import com.batis.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.batis.pojo.Result;

import java.util.List;
@Slf4j
@RestController
public class DeptController {
    //private static final Logger log = LoggerFactory.getLogger(DeptController.class);
    @Autowired
    private DeptService deptService;
    @RequestMapping(value = "/depts",method = RequestMethod.GET)
    public Result list(String name){
        log.info("查询全部数据, name={}", name);
        List<Dept> deptList=deptService.find(name);
        return Result.success(deptList);
    }
    @DeleteMapping("/depts")
    public Result delete( Integer id){
        //System.out.println("根据id删除部门:"+id);
        log.info("根据id删除部门:{}",id);
        deptService.deleteById(id);
        return Result.success();
    }
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept){
        //System.out.println("新增部门："+dept);
        log.info("新增部门：{}",dept);
        deptService.add(dept);
        return Result.success();
    }
    @GetMapping("/depts/{id}")
    public Result get(@PathVariable Integer id){
        //System.out.println("根据id查询部门："+id);
        log.info("根据id查询部门：{}",id);
        Dept dept=deptService.get(id);
        return Result.success(dept);
    }
    @PutMapping("/depts")
    public Result  update(@RequestBody Dept dept){
        //System.out.println("修改部门："+dept);
        log.info("修改部门：{}",dept);
        deptService.update(dept);
        return Result.success();
    }
}
