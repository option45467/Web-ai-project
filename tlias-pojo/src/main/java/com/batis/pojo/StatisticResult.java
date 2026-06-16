package com.batis.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 统计结果类（用于学历统计、班级统计等）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatisticResult {
    private String name;   // 名称（学历/班级名称等）
    private Integer value; // 数值（人数/数量等）
}
