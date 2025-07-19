package com.dkd.manage.domain.dto;

import com.dkd.manage.domain.Channel;
import lombok.Data;

import java.util.List;

/**
 * @Classname ChannelDto
 * @Description
 * @Date 2025/7/20 4:45
 * @Created by Orion
 */

@Data
public class ChannelDto {

    private String innerCode;

    List<Channel> channelList;
}
