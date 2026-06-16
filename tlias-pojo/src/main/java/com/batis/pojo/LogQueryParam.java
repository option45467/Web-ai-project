package com.batis.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

/**
 * 日志查询参数
 */
@Data
public class LogQueryParam {
    private Integer page = 1;           // 页码
    private Integer pageSize = 10;      // 每页条数
    
    private Integer operateEmpId;       // 操作人ID
    private String className;           // 类名（模糊查询）
    private String methodName;          // 方法名（模糊查询）
    
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime beginTime;    // 开始时间
    
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;      // 结束时间
}