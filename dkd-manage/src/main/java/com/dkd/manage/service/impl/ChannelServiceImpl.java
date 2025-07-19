package com.dkd.manage.service.impl;

import com.dkd.common.utils.DateUtils;
import com.dkd.manage.domain.Channel;
import com.dkd.manage.domain.vo.ChannelVo;
import com.dkd.manage.mapper.ChannelMapper;
import com.dkd.manage.service.IChannelService;
import net.sf.jsqlparser.expression.CastExpression;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 售货机货道Service业务层处理
 * 
 * @author Orion.Guan
 * @date 2025-07-01
 */
@Service
public class ChannelServiceImpl implements IChannelService 
{
    @Autowired
    private ChannelMapper channelMapper;

    /**
     * 查询售货机货道
     * 
     * @param id 售货机货道主键
     * @return 售货机货道
     */
    @Override
    public Channel selectChannelById(Long id)
    {
        return channelMapper.selectChannelById(id);
    }

    /**
     * 查询售货机货道列表
     * 
     * @param channel 售货机货道
     * @return 售货机货道
     */
    @Override
    public List<Channel> selectChannelList(Channel channel)
    {
        return channelMapper.selectChannelList(channel);
    }

    /**
     * 新增售货机货道
     * 
     * @param channel 售货机货道
     * @return 结果
     */
    @Override
    public int insertChannel(Channel channel)
    {
        channel.setCreateTime(DateUtils.getNowDate());
        return channelMapper.insertChannel(channel);
    }

    /**
     * 修改售货机货道
     * 
     * @param channel 售货机货道
     * @return 结果
     */
    @Override
    public int updateChannel(Channel channel)
    {
        channel.setUpdateTime(DateUtils.getNowDate());
        return channelMapper.updateChannel(channel);
    }

    /**
     * 批量删除售货机货道
     * 
     * @param ids 需要删除的售货机货道主键
     * @return 结果
     */
    @Override
    public int deleteChannelByIds(Long[] ids)
    {
        return channelMapper.deleteChannelByIds(ids);
    }

    /**
     * 删除售货机货道信息
     * 
     * @param id 售货机货道主键
     * @return 结果
     */
    @Override
    public int deleteChannelById(Long id)
    {
        return channelMapper.deleteChannelById(id);
    }

    /**
     * 查询售货机货道列表
     * @param innerCode 售货机货道
     * @return 售货机货道
     */
    @Override
    public List<ChannelVo> selectChannelVoList(String innerCode) {
        return channelMapper.selectChannelVoList(innerCode);
    }

    /**
     * 批量修改售货机货道关联的产品
     * @param channelList
     * @return
     */
    @Override
    public int setChannel(List<Channel> channelList) {
        //只修改已存在的货道关联产品
        List<Channel> channelList1 = channelList.stream().map(channel -> {
            Channel channel1 = channelMapper.selectChannelByCode(channel.getInnerCode(), channel.getChannelCode());
            if (channel1 == null){
                throw new RuntimeException(channel+"货道不存在");
            }
            channel1.setSkuId(channel.getSkuId());
            channel.setUpdateTime(DateUtils.getNowDate());
            return channel1;
        }).collect(Collectors.toList());
        return channelMapper.updateChannels(channelList1);
    }
}
