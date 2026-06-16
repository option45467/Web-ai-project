package com.batis.controller;

import com.batis.pojo.ClazzCountResponse;
import com.batis.pojo.Job;
import com.batis.pojo.Result;
import com.batis.pojo.StatisticResult;
import com.batis.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/report")
@RestController
public class ReportController {
    @Autowired
    private ReportService reportService;
    @GetMapping("/empJobData")
    public Result getempJobData(){
        log.info("统计员工人数");
        Job job=reportService.getempJobData();
        return Result.success(job);
    }
   @GetMapping("/empGenderData")
    public Result getEmpGender(){
       log.info("统计员工性别");
       List<Map<String,Object>> genderList=reportService.getEmpGender();
       return Result.success(genderList);
   }
    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData() {
        log.info("开始统计学员学历分布");

        try {
            List<StatisticResult> data = reportService.getStudentDegreeData();
            return Result.success(data);
        } catch (Exception e) {
            log.error("学历统计失败: {}", e.getMessage());
            return Result.error("统计失败: " + e.getMessage());
        }
    }
        @GetMapping("/studentCountData")
        public Result getStudentCountData() {
            log.info("开始统计班级人数");

            try {
                ClazzCountResponse data = reportService.getStudentCountData();
                return Result.success(data);
            } catch (Exception e) {
                log.error("班级人数统计失败: {}", e.getMessage());
                return Result.error("统计失败: " + e.getMessage());
            }
        }

}
