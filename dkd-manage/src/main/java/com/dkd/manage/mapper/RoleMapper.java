package com.dkd.manage.mapper;

import java.util.List;
import com.dkd.manage.domain.Role;

/**
 * 角色列表Mapper接口
 * 
 * @author Orion
 * @date 2025-06-03
 */
public interface RoleMapper 
{
    /**
     * 查询角色列表
     * 
     * @param roleId 角色列表主键
     * @return 角色列表
     */
    public Role selectRoleByRoleId(Long roleId);

    /**
     * 查询角色列表列表
     * 
     * @param role 角色列表
     * @return 角色列表集合
     */
    public List<Role> selectRoleList(Role role);

    /**
     * 新增角色列表
     * 
     * @param role 角色列表
     * @return 结果
     */
    public int insertRole(Role role);

    /**
     * 修改角色列表
     * 
     * @param role 角色列表
     * @return 结果
     */
    public int updateRole(Role role);

    /**
     * 删除角色列表
     * 
     * @param roleId 角色列表主键
     * @return 结果
     */
    public int deleteRoleByRoleId(Long roleId);

    /**
     * 批量删除角色列表
     * 
     * @param roleIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteRoleByRoleIds(Long[] roleIds);
}
