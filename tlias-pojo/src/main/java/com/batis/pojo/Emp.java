package com.batis.pojo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class Emp {
    private Integer id;              // 员工ID
    private String username;         // 用户名
    private String password;         // 密码
    private String name;             // 姓名
    private Integer gender;          // 性别：1-男，0-女
    private String phone;            // 手机号
    private Integer job;             // 职位
    private Integer salary;          // 薪资
    private String image;            // 头像
    private LocalDate entryDate;     // 入职日期
    private Integer deptId;          // 部门ID
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime;
    private String deptName;
    private List<EmpExpr> exprList;
}