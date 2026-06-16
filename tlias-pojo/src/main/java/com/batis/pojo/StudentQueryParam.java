package com.batis.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@Data
public class StudentQueryParam {
    private Integer page = 1;          // 页码
    private Integer pageSize = 10;     // 每页条数

    private String name;               // 学员姓名（模糊查询）
    private Integer gender;            // 性别：1男 2女
    private Integer clazzId;           // 班级ID
    private Integer isCollege;         // 是否来自院校：1是 0否
    private Integer degree;            // 最高学历

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate beginGraduationDate;  // 毕业开始时间

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endGraduationDate;    // 毕业结束时间
}
