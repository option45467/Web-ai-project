package com.batis.mapper;

import com.batis.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    @Select("<script>select id,name,dept.create_time createTime,dept.update_time updateTime from dept" +
            "<where><if test='name != null and name != \"\"'>and name like concat('%', #{name}, '%')</if></where>" +
            " order by id asc</script>")
    List<Dept> find(String name);
    @Delete("delete from dept where id=#{id}")
    void deleteById(Integer id);
    @Insert("insert into dept (name, create_time, update_time) values (#{name},#{createTime},#{updateTime})")
    void insert(Dept dept);
    @Select("select id,name, create_time, update_time from  dept where id=#{id}")
    Dept get(Integer id);
    @Update("update dept set name=#{name},update_time=#{updateTime} where id=#{id}")
    void update(Dept dept);
}
