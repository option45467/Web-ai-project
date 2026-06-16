package com.batis.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 班级统计结果类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClazzStatisticResult {
    private String clazzName;  // 班级名称
    private Integer count;     // 人数
}
