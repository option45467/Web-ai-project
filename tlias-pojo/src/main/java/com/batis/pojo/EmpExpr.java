package com.batis.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * 员工工作经历实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpExpr {
    private Integer id;          // 经历ID
    private Integer empId;       // 员工ID
    private LocalDate begin;     // 开始日期
    private LocalDate end;       // 结束日期
    private String company;      // 公司名称
    private String job;          // 职位名称
}