package com.dkd.manage.service.impl;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import com.dkd.common.utils.DateUtils;
import com.dkd.manage.domain.Partner;
import com.dkd.manage.domain.Region;
import com.dkd.manage.domain.vo.NodeVo;
import com.dkd.manage.mapper.PartnerMapper;
import com.dkd.manage.mapper.RegionMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.dkd.manage.mapper.NodeMapper;
import com.dkd.manage.domain.Node;
import com.dkd.manage.service.INodeService;

/**
 * 点位管理Service业务层处理
 * 
 * @author orion.guan
 * @date 2025-05-22
 */
@Service
public class NodeServiceImpl implements INodeService
{
    @Autowired
    private NodeMapper nodeMapper;

    @Autowired
    private RegionMapper regionMapper;

    @Autowired
    private PartnerMapper partnerMapper;

    /**
     * 查询点位管理
     * 
     * @param id 点位管理主键
     * @return 点位管理
     */
    @Override
    public Node selectNodeById(Long id)
    {
        return nodeMapper.selectNodeById(id);
    }

    /**
     * 查询点位管理列表
     * 
     * @param node 点位管理
     * @return 点位管理
     */
    @Override
    public List<Node> selectNodeList(Node node)
    {
        return nodeMapper.selectNodeList(node);
    }

    /**
     * 新增点位管理
     * 
     * @param node 点位管理
     * @return 结果
     */
    @Override
    public int insertNode(Node node)
    {
        node.setCreateTime(DateUtils.getNowDate());
        return nodeMapper.insertNode(node);
    }

    /**
     * 修改点位管理
     * 
     * @param node 点位管理
     * @return 结果
     */
    @Override
    public int updateNode(Node node)
    {
        node.setUpdateTime(DateUtils.getNowDate());
        return nodeMapper.updateNode(node);
    }

    /**
     * 批量删除点位管理
     * 
     * @param ids 需要删除的点位管理主键
     * @return 结果
     */
    @Override
    public int deleteNodeByIds(Long[] ids)
    {
        return nodeMapper.deleteNodeByIds(ids);
    }

    /**
     * 删除点位管理信息
     * 
     * @param id 点位管理主键
     * @return 结果
     */
    @Override
    public int deleteNodeById(Long id)
    {
        return nodeMapper.deleteNodeById(id);
    }

    /**
     * 查询点位管理列表
     *
     * @param node 点位管理
     * @return 点位管理
     */
    @Override
    public List<NodeVo> selectNodeVoList(Node node)
    {
        //查询出所有的分页条件点位集合
        List<Node> nodeList = nodeMapper.selectNodeList(node);

        //循环遍历集合查询其对应区域名称、合作商名称
        List<NodeVo> nodeVoList = nodeList.stream().map(nodeItem -> {
            Region region = regionMapper.selectRegionById(nodeItem.getRegionId());
            Partner partner = partnerMapper.selectPartnerById(nodeItem.getPartnerId());
            NodeVo nodeVo = new NodeVo();
            BeanUtils.copyProperties(nodeItem, nodeVo);
            nodeVo.setRegionName(region.getRegionName());
            nodeVo.setPartnerName(partner.getPartnerName());
            return nodeVo;
        }).collect(Collectors.toList());
        return nodeVoList;
    }
}
