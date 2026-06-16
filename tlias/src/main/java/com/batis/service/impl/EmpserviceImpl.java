package com.batis.service.impl;

import com.batis.mapper.EmpExprMapper;
import com.batis.mapper.EmpMapper;
import com.batis.mapper.OperateLogMapper;
import com.batis.pojo.*;
import com.batis.service.EmpService;
import com.batis.utils.JwtUtils;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
@Slf4j
public class EmpserviceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private OperateLogMapper operateLogMapper;

    //@Override
   // public PageResult<Emp> page(Integer page, Integer pageSize) {
       // long toatl= empMapper.count();
       //Integer start=(page-1)*pageSize;
       // List<Emp> rows=empMapper.list(start,pageSize);
        //return new PageResult<Emp>(toatl,rows);
    //}
    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());
        List<Emp> empList=empMapper.list(empQueryParam);
        Page<Emp> p=(Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }
    @Transactional
    @Override
    public void add(Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insert(emp);
        List<EmpExpr> exprList=emp.getExprList();
        if (!CollectionUtils.isEmpty(exprList)) {
            exprList.forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });
            empExprMapper.insertBatch(exprList);
        }
    }
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void delete(List<Integer> ids) {
        empMapper.delete(ids);
        empExprMapper.deleteByEmpIds(ids);
    }

    @Override
    public Emp get(Integer id) {
        return empMapper.get(id);
    }
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void update(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));
        List<EmpExpr> exprList=emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
            empExprMapper.insertBatch(exprList);
        }
    }

    @Override
    public LoginInfo login(Emp emp) {
       Emp e= empMapper.login(emp);
       if(e !=null){
         log.info("登录成功，员工信息：{}",e);
           Map<String,Object> claims=new HashMap<>();
           claims.put("id",e.getId());
           claims.put("username",e.getUsername());
           String jwt=JwtUtils.generateToken(claims);
         return new LoginInfo(e.getId(),e.getUsername(),e.getName(),jwt);
       }
        return null;
    }
    /**
     * 分页查询日志列表
     * @param param 查询参数
     * @return 分页结果
     */
    public PageResult<OperateLog> page(LogQueryParam param) {
        // 1. 设置默认值
        if (param.getPage() == null || param.getPage() <= 0) {
            param.setPage(1);
        }
        if (param.getPageSize() == null || param.getPageSize() <= 0) {
            param.setPageSize(10);
        }

        // 2. 开启分页
        PageHelper.startPage(param.getPage(), param.getPageSize());

        // 3. 执行查询
        List<OperateLog> list = operateLogMapper.pageList(param);

        // 4. 获取分页信息
        Page<OperateLog> page = (Page<OperateLog>) list;

        // 5. 返回结果
        return new PageResult<>(page.getTotal(), page.getResult());
    }
}

