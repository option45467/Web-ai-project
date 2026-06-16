package com.batis.service.impl;

import com.batis.mapper.StudentMapper;
import com.batis.pojo.*;
import com.batis.service.StudentService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
@Slf4j
@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    StudentMapper studentMapper;
    @Override
    public PageResult<Student> page(StudentQueryParam param) {
        // 1. 开启分页
        PageHelper.startPage(param.getPage(), param.getPageSize());

        // 2. 执行查询
        List<Student> list = studentMapper.list(param);

        // 3. 转换为分页结果
        Page<Student> page = (Page<Student>) list;

        // 4. 返回结果
        return new PageResult<>(page.getTotal(), page.getResult());
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void delete(List<Integer> ids) {
        studentMapper.delete(ids);
    }

    @Transactional(rollbackFor = Exception.class)
    public void add(Student student) {
        // 参数校验
        if (student.getName() == null || student.getName().isEmpty()) {
            throw new RuntimeException("学员姓名不能为空");
        }
        if (student.getNo() == null || student.getNo().isEmpty()) {
            throw new RuntimeException("学号不能为空");
        }
        if (student.getGender() == null) {
            throw new RuntimeException("性别不能为空");
        }
        if (student.getPhone() == null || student.getPhone().isEmpty()) {
            throw new RuntimeException("手机号不能为空");
        }
        if (student.getIdCard() == null || student.getIdCard().isEmpty()) {
            throw new RuntimeException("身份证号不能为空");
        }
        if (student.getClazzId() == null) {
            throw new RuntimeException("班级ID不能为空");
        }

        // ========== 设置默认值 ==========
        if (student.getViolationCount() == null) {
            student.setViolationCount((short) 0);
        }
        if (student.getViolationScore() == null) {
            student.setViolationScore((short) 0);
        }
        if (student.getIsCollege() == null) {
            student.setIsCollege(0);
        }
        // ================================

        studentMapper.insert(student);
        log.info("添加学员成功, id: {}, name: {}", student.getId(), student.getName());
    }


    @Override
    public Student get(Integer id) {
        return studentMapper.get(id);
    }

    @Transactional(rollbackFor = Exception.class)
    public void update(Student student) {
        // 1. 校验ID
        if (student.getId() == null || student.getId() <= 0) {
            throw new RuntimeException("学员ID不能为空");
        }

        // 2. 检查学员是否存在
        Student existStudent = studentMapper.get(student.getId());
        if (existStudent == null) {
            throw new RuntimeException("学员不存在，id: " + student.getId());
        }

        // 3. 执行更新
        int result = studentMapper.update(student);
        if (result != 1) {
            throw new RuntimeException("修改学员失败");
        }

        log.info("修改学员成功, id: {}, name: {}", student.getId(), student.getName());
    }
    @Transactional(rollbackFor = Exception.class)
    public void violation(Integer id, Integer score) {
        // 1. 参数校验
        if (id == null || id <= 0) {
            throw new RuntimeException("学员ID不能为空");
        }
        if (score == null || score <= 0) {
            throw new RuntimeException("扣除分数必须大于0");
        }

        // 2. 检查学员是否存在
        Student student = studentMapper.getById(id);
        if (student == null) {
            throw new RuntimeException("学员不存在，id: " + id);
        }

        // 3. 执行违纪处理
        int result = studentMapper.updateViolation(id, score);
        if (result != 1) {
            throw new RuntimeException("违纪处理失败");
        }

        log.info("违纪处理成功, id: {}, 扣除分数: {}", id, score);
    }
}
