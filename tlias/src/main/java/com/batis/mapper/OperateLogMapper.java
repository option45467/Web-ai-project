package com.batis.mapper;

import com.batis.pojo.LogQueryParam;
import com.batis.pojo.OperateLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OperateLogMapper {
    @Insert("INSERT INTO operate_log(operate_emp_id, operate_time, class_name, " +
            "method_name, method_params, return_value, cost_time) " +
            "VALUES(#{operateEmpId}, NOW(), #{className}, #{methodName}, " +
            "#{methodParams}, #{returnValue}, #{costTime})")
    public void insert(OperateLog log);
    /**
     * 分页查询日志列表
     * @param param 查询参数
     * @return 日志列表
     */
    List<OperateLog> pageList(LogQueryParam param);

    /**
     * 统计总数
     * @param param 查询参数
     * @return 总记录数
     */
    Long count(LogQueryParam param);
}
