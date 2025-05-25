package com.dkd.manage.domain.vo;

import com.dkd.manage.domain.Node;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Classname NodeVo
 * @Description
 * @Date 2025/5/26 4:20
 * @Created by Orion
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class NodeVo extends Node {
    //定义区域名称和合作商名称
    private String regionName;

    private String partnerName;
}
