package com.batis.service;

import com.batis.pojo.Dept;

import java.util.List;

public interface DeptService {
    List<Dept> find(String name);

    void deleteById(Integer id);

    void add(Dept dept);

    Dept get(Integer id);

    void update(Dept dept);
}
