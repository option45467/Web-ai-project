package com.batis.service;

import com.batis.pojo.ClazzCountResponse;
import com.batis.pojo.Job;
import com.batis.pojo.StatisticResult;

import java.util.List;
import java.util.Map;

public interface ReportService {
    Job getempJobData();

    List<Map<String, Object>> getEmpGender();

    List<StatisticResult> getStudentDegreeData();

    ClazzCountResponse getStudentCountData();
}
