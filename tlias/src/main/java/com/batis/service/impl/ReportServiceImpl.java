package com.batis.service.impl;

import com.batis.mapper.EmpMapper;
import com.batis.mapper.StudentMapper;
import com.batis.pojo.ClazzCountResponse;
import com.batis.pojo.ClazzStatisticResult;
import com.batis.pojo.Job;
import com.batis.pojo.StatisticResult;
import com.batis.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
@Slf4j
@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    StudentMapper studentMapper;
    @Override
    public Job getempJobData() {
        List<Map<String,Object>> list=empMapper.countEmpData();
        List<Object> joblist=list.stream().map(dataMap-> dataMap.get("pos")).toList();
        List<Object> datalist=list.stream().map(dataMap-> dataMap.get("num")).toList();
        return new Job(joblist,datalist);
    }

    @Override
    public List<Map<String, Object>> getEmpGender() {
        return empMapper.countEmpGenderData();
    }
    public List<StatisticResult> getStudentDegreeData() {
        List<StatisticResult> result = studentMapper.getDegreeStatistics();
        log.info("学历统计完成，共 {} 种学历", result.size());
        return result;
    }
    public ClazzCountResponse getStudentCountData() {
        // 1. 查询统计数据
        List<ClazzStatisticResult> list = studentMapper.getClazzStudentCount();

        // 2. 分离班级名称和人数
        List<String> clazzList = new ArrayList<>();
        List<Integer> countList = new ArrayList<>();

        for (ClazzStatisticResult result : list) {
            clazzList.add(result.getClazzName());
            countList.add(result.getCount());
        }

        log.info("班级人数统计完成，共 {} 个班级", clazzList.size());

        // 3. 返回封装结果
        return new ClazzCountResponse(clazzList, countList);
    }
}
