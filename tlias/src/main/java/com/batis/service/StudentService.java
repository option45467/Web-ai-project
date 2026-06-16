package com.batis.service;

import com.batis.pojo.PageResult;
import com.batis.pojo.Student;
import com.batis.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    PageResult<Student> page(StudentQueryParam param);

    void delete(List<Integer> ids);

    void add(Student student);

    Student get(Integer id);

    void update(Student student);

    void violation(Integer id, Integer score);
}
