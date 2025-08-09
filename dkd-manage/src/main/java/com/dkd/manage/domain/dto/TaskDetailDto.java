package com.dkd.manage.domain.dto;

import lombok.Data;

/**
 * @Classname TaskDetailDto
 * @Description
 * @Date 2025/8/9 21:40
 * @Created by Orion
 */

@Data
public class TaskDetailDto {

    private String channelCode;

    private Integer expectCapacity;

    private Long skuId;

    private String skuName;

    private String skuImage;
}
