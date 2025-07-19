package com.dkd.manage.mapper;

import com.dkd.manage.domain.Channel;
import com.dkd.manage.domain.vo.ChannelVo;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 售货机货道Mapper接口
 * 
 * @author Orion.Guan
 * @date 2025-07-01
 */
public interface ChannelMapper 
{
    /**
     * 查询售货机货道
     * 
     * @param id 售货机货道主键
     * @return 售货机货道
     */
    public Channel selectChannelById(Long id);

    /**
     * 查询售货机货道列表
     * 
     * @param channel 售货机货道
     * @return 售货机货道集合
     */
    public List<Channel> selectChannelList(Channel channel);

    /**
     * 新增售货机货道
     * 
     * @param channel 售货机货道
     * @return 结果
     */
    public int insertChannel(Channel channel);

    /**
     * 修改售货机货道
     * 
     * @param channel 售货机货道
     * @return 结果
     */
    public int updateChannel(Channel channel);

    /**
     * 删除售货机货道
     * 
     * @param id 售货机货道主键
     * @return 结果
     */
    public int deleteChannelById(Long id);

    /**
     * 批量删除售货机货道
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteChannelByIds(Long[] ids);

    /**
     * 批量插入货道信息
     * @return
     */
    int batchesInsertChannel(@Param("channelList") List<Channel> channelList);


    /**
     * 查询货道信息
     * @return
     */
    List<ChannelVo> selectChannelVoList(String innerCode);

    /**
     * 查询货道
     * @param innerCode
     * @param channelCode
     * @return
     */
    @Select("select * from dkd_vending_machine.tb_channel where inner_code = #{innerCode} and channel_code = #{channelCode}")
    Channel selectChannelByCode(@Param("innerCode") String innerCode, @Param("channelCode") String channelCode);

    /**
     * 批量修改货道关联的产品
     * @param channelList1
     * @return
     */
    int updateChannels( @Param("channelList1") List<Channel> channelList1);
}
