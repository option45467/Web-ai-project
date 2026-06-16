package com.batis.service;

import com.batis.pojo.*;

import java.util.List;

public interface ClazzService {

    List<Dept> find();

    void deleteById(Integer id);

    void add(Clazz clazz);

    Clazz get(Integer id);

    void update(Clazz clazz);

    PageResult<Clazz> page(ClazzQueryParam param);
}
