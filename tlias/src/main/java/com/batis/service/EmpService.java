package com.batis.service;

import com.batis.pojo.*;

import java.util.List;

public interface EmpService {
    PageResult<Emp> page(EmpQueryParam empQueryParam);
    void add(Emp emp);

    void delete(List<Integer> ids);

    Emp get(Integer id);

    void update(Emp emp);

    LoginInfo login(Emp emp);

    PageResult<OperateLog> page(LogQueryParam param);
}
