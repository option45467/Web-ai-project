package com.batis.mapper;

import com.batis.pojo.ClazzStatisticResult;
import com.batis.pojo.StatisticResult;
import com.batis.pojo.Student;
import com.batis.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentMapper {

    /**
     * 分页查询学员列表
     */
    List<Student> list(StudentQueryParam param);

    void delete(List<Integer> ids);
    @Insert("INSERT INTO student(name, no, gender, phone, id_card, is_college, " +
            "address, degree, graduation_date, clazz_id, violation_count, " +
            "violation_score, create_time, update_time) " +
            "VALUES(#{name}, #{no}, #{gender}, #{phone}, #{idCard}, #{isCollege}, " +
            "#{address}, #{degree}, #{graduationDate}, #{clazzId}, #{violationCount}, " +
            "#{violationScore}, NOW(), NOW())")
    void insert(Student student);

    Student get(Integer id);

    int update(Student student);
    @Select("SELECT * FROM student WHERE id = #{id}")
    Student getById(Integer id);
    @Update("UPDATE student SET " +
            "violation_count = violation_count + 1, " +
            "violation_score = violation_score + #{score}, " +
            "update_time = NOW() " +
            "WHERE id = #{id}")
    int updateViolation(@Param("id") Integer id, @Param("score") Integer score);
    List<StatisticResult> getDegreeStatistics();
    @Select("SELECT " +
            "c.name as clazz_name, " +
            "COUNT(s.id) as count " +
            "FROM clazz c " +
            "LEFT JOIN student s ON c.id = s.clazz_id " +
            "GROUP BY c.id, c.name " +
            "ORDER BY c.id")
    List<ClazzStatisticResult> getClazzStudentCount();
}