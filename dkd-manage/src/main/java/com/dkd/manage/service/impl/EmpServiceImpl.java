package com.dkd.manage.service.impl;

import com.dkd.common.utils.DateUtils;
import com.dkd.manage.domain.Emp;
import com.dkd.manage.domain.Region;
import com.dkd.manage.domain.Role;
import com.dkd.manage.mapper.EmpMapper;
import com.dkd.manage.mapper.RegionMapper;
import com.dkd.manage.mapper.RoleMapper;
import com.dkd.manage.service.IEmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 员工列表Service业务层处理
 * 
 * @author Orion
 * @date 2025-06-03
 */
@Service
public class EmpServiceImpl implements IEmpService 
{
    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private RegionMapper regionMapper;

    @Autowired
    private RoleMapper roleMapper;

    /**
     * 查询员工列表
     * 
     * @param id 员工列表主键
     * @return 员工列表
     */
    @Override
    public Emp selectEmpById(Long id)
    {
        return empMapper.selectEmpById(id);
    }

    /**
     * 查询员工列表列表
     * 
     * @param emp 员工列表
     * @return 员工列表
     */
    @Override
    public List<Emp> selectEmpList(Emp emp)
    {
        return empMapper.selectEmpList(emp);
    }

    /**
     * 新增员工列表
     * 
     * @param emp 员工列表
     * @return 结果
     */
    @Override
    public int insertEmp(Emp emp)
    {
        //封装冗余字段
        Region region = regionMapper.selectRegionById(emp.getRegionId());
        Role role = roleMapper.selectRoleByRoleId(emp.getRoleId());
        emp.setRegionName(region.getRegionName());
        emp.setRoleCode(role.getRoleCode());
        emp.setRoleName(role.getRoleName());
        emp.setCreateTime(DateUtils.getNowDate());
        return empMapper.insertEmp(emp);
    }

    /**
     * 修改员工列表
     * 
     * @param emp 员工列表
     * @return 结果
     */
    @Override
    public int updateEmp(Emp emp)
    {
        //封装冗余字段
        Region region = regionMapper.selectRegionById(emp.getRegionId());
        Role role = roleMapper.selectRoleByRoleId(emp.getRoleId());
        emp.setRegionName(region.getRegionName());
        emp.setRoleCode(role.getRoleCode());
        emp.setRoleName(role.getRoleName());
        emp.setUpdateTime(DateUtils.getNowDate());
        return empMapper.updateEmp(emp);
    }

    /**
     * 批量删除员工列表
     * 
     * @param ids 需要删除的员工列表主键
     * @return 结果
     */
    @Override
    public int deleteEmpByIds(Long[] ids)
    {
        return empMapper.deleteEmpByIds(ids);
    }

    /**
     * 删除员工列表信息
     * 
     * @param id 员工列表主键
     * @return 结果
     */
    @Override
    public int deleteEmpById(Long id)
    {
        return empMapper.deleteEmpById(id);
    }
}
