package com.dkd.manage.service;

import com.dkd.manage.domain.VendingMachine;

import java.util.List;

/**
 * 设备管理Service接口
 * 
 * @author Orion.Guan
 * @date 2025-07-01
 */
public interface IVendingMachineService 
{
    /**
     * 查询设备管理
     * 
     * @param id 设备管理主键
     * @return 设备管理
     */
    public VendingMachine selectVendingMachineById(Long id);

    /**
     * 查询设备管理列表
     * 
     * @param vendingMachine 设备管理
     * @return 设备管理集合
     */
    public List<VendingMachine> selectVendingMachineList(VendingMachine vendingMachine);

    /**
     * 新增设备管理
     * 
     * @param vendingMachine 设备管理
     * @return 结果
     */
    public int insertVendingMachine(VendingMachine vendingMachine);

    /**
     * 修改设备管理
     * 
     * @param vendingMachine 设备管理
     * @return 结果
     */
    public int updateVendingMachine(VendingMachine vendingMachine);

    /**
     * 批量删除设备管理
     * 
     * @param ids 需要删除的设备管理主键集合
     * @return 结果
     */
    public int deleteVendingMachineByIds(Long[] ids);

    /**
     * 删除设备管理信息
     * 
     * @param id 设备管理主键
     * @return 结果
     */
    public int deleteVendingMachineById(Long id);

    /**
     * 查询负责该设备的运营人员
     * 1、根据设备编码获取查询设备表获取到设备详情，从而获取设备所属区域id
     * 2、然后根据区域ID查询员工表，获取该区域下所处员工
     * 3、筛选出运营人员、启用状态的员工列表并返回
     * @param innerCode
     * @return
     */
    VendingMachine selectVendingMachineByCode(String innerCode);
}
