package com.dkd.manage.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.dkd.common.utils.DateUtils;
import com.dkd.manage.domain.Policy;
import com.dkd.manage.domain.VendingMachine;
import com.dkd.manage.domain.vo.PolicyVo;
import com.dkd.manage.mapper.PolicyMapper;
import com.dkd.manage.mapper.VendingMachineMapper;
import com.dkd.manage.service.IPolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 策略管理Service业务层处理
 * 
 * @author Orion.Guan
 * @date 2025-07-06
 */
@Service
public class PolicyServiceImpl implements IPolicyService 
{
    @Autowired
    private PolicyMapper policyMapper;

    @Autowired
    private VendingMachineMapper vendingMachineMapper;

    /**
     * 查询策略管理
     * 
     * @param policyId 策略管理主键
     * @return 策略管理
     */
    @Override
    public PolicyVo selectPolicyByPolicyId(Long policyId)
    {
        //查询策略
        Policy policy = policyMapper.selectPolicyByPolicyId(policyId);
        PolicyVo policyVo = new PolicyVo();
        BeanUtil.copyProperties(policy,policyVo);

        //查询使用策略下的设备
        VendingMachine vendingMachine = new VendingMachine();
        vendingMachine.setPolicyId(policyId);
        List<VendingMachine> vendingMachines = vendingMachineMapper.selectVendingMachineList(vendingMachine);
        policyVo.setVmList(vendingMachines);
        return policyVo;
    }

    /**
     * 查询策略管理列表
     * 
     * @param policy 策略管理
     * @return 策略管理
     */
    @Override
    public List<Policy> selectPolicyList(Policy policy)
    {
        return policyMapper.selectPolicyList(policy);
    }

    /**
     * 新增策略管理
     * 
     * @param policy 策略管理
     * @return 结果
     */
    @Override
    public int insertPolicy(Policy policy)
    {
        policy.setCreateTime(DateUtils.getNowDate());
        return policyMapper.insertPolicy(policy);
    }

    /**
     * 修改策略管理
     * 
     * @param policy 策略管理
     * @return 结果
     */
    @Override
    public int updatePolicy(Policy policy)
    {
        policy.setUpdateTime(DateUtils.getNowDate());
        return policyMapper.updatePolicy(policy);
    }

    /**
     * 批量删除策略管理
     * 
     * @param policyIds 需要删除的策略管理主键
     * @return 结果
     */
    @Override
    public int deletePolicyByPolicyIds(Long[] policyIds)
    {
        return policyMapper.deletePolicyByPolicyIds(policyIds);
    }

    /**
     * 删除策略管理信息
     * 
     * @param policyId 策略管理主键
     * @return 结果
     */
    @Override
    public int deletePolicyByPolicyId(Long policyId)
    {
        return policyMapper.deletePolicyByPolicyId(policyId);
    }
}
