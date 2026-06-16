package com.batis.controller;

import com.batis.pojo.*;
import com.batis.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;
    @GetMapping
    public Result page(EmpQueryParam empQueryParam)
    {
        log.info("分页查询：{}，{},{}，{}",empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }
    @PostMapping
    public Result add(@RequestBody Emp emp){
        log.info("新增员工：{}",emp);
        empService.add(emp);
        return Result.success();
    }
    @DeleteMapping("/batch")
    public Result delete(@RequestParam List<Integer> ids){
        log.info("根据id批量删除员工：{}",ids);
        empService.delete(ids);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result get(@PathVariable Integer id){
        log.info("根据id查询员工：{}",id);
        Emp emp=empService.get(id);
        return Result.success(emp);
    }
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工：{}",emp);
        empService.update(emp);
        return Result.success();
    }
    /**
     * 日志列表分页查询
     * GET /log/page?page=1&pageSize=10
     * @param param 查询参数
     * @return 分页结果
     */
    @GetMapping("/page")
    public Result page(LogQueryParam param) {
        log.info("日志分页查询, page={}, pageSize={}", param.getPage(), param.getPageSize());

        try {
            PageResult<OperateLog> pageResult = empService.page(param);
            return Result.success(pageResult);
        } catch (Exception e) {
            log.error("日志查询失败: {}", e.getMessage(), e);
            return Result.error("查询失败: " + e.getMessage());
        }

    }
}
