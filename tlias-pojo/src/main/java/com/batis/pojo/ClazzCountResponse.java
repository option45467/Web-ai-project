package com.batis.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * 班级统计响应类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClazzCountResponse {
    private List<String> clazzList;  // 班级名称列表
    private List<Integer> countList; // 对应的人数列表（前端期望字段名）
}
