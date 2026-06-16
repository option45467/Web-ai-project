package com.batis.mapper;

import com.batis.pojo.Emp;
import com.batis.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
    //@Select("select count(*) from emp e left join  dept d on e.dept_id = d.id")
    //public Long count();

    //@Select("select e.*,d.name deptName from emp e left join  dept d on e.dept_id = d.id order by e.update_time desc limit #{start},#{pagesize}")
   // public List<Emp> list(Integer start,Integer pagesize);
    //@Select("select e.*,d.name deptName from emp e left join  dept d on e.dept_id = d.id order by e.update_time desc")
    public List<Emp> list(EmpQueryParam empQueryParam);
    @Options(useGeneratedKeys = true,keyProperty = "id")
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
            "VALUES (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptiId},#{createTime},#{updateTime})"
            )
    void insert(Emp emp);

    void delete(List<Integer> ids);
    
    Emp get(Integer id);

    void updateById(Emp emp);

    List<Map<String,Object>> countEmpData();

    List<Map<String, Object>> countEmpGenderData();

    @Select("select id,emp.username,name from emp where username=#{username} and password=#{password}")
    Emp login(Emp emp);
}
