package com.batis.mapper;

import com.batis.pojo.Clazz;
import com.batis.pojo.ClazzQueryParam;
import com.batis.pojo.Dept;
import com.batis.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
@Mapper
public interface ClazzMapper {
    @Select("select id,name,clazz.create_time createTime,clazz.update_time updateTime from clazz order by update_time desc")
    List<Dept> find();

    @Delete("delete from clazz where id=#{id}")
    void deleteById(Integer id);

    @Insert("insert into clazz (name, room, begin_date,end_date,master_id,subject) values (#{name},#{room},#{beginDate},#{endDate},#{masterId},#{subject})")
    void insert(Clazz clazz);

    @Select("select id,name, room, begin_date,end_date,master_id,subject," +
            "CASE WHEN begin_date > CURDATE() THEN '未开班' WHEN end_date < CURDATE() THEN '已结课' ELSE '在读' END as status," +
            "create_time,update_time from clazz where id=#{id}")
    Clazz get(Integer id);

    @Update("update clazz set name=#{name}, room=#{room}, begin_date=#{beginDate},end_date=#{endDate},master_id=#{masterId},subject=#{subject} where id=#{id}")
    void update(Clazz  clazz);

    List<Clazz> list(ClazzQueryParam param);
}
