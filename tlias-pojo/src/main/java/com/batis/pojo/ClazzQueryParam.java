package com.batis.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@Data
public class ClazzQueryParam {
    private Integer page = 1;          // 页码
    private Integer pageSize = 10;     // 每页条数

    private String name;               // 班级名称（模糊查询）
    private String status;             // 状态：未开班/在读/已结课
    private Integer masterId;          // 班主任ID
    private String masterName;         // 班主任姓名（模糊查询）

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate beginDate;       // 开班开始时间

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;         // 开班结束时间
}
