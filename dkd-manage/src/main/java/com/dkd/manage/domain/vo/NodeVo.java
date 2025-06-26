package com.dkd.manage.domain.vo;

import com.dkd.manage.domain.Node;
import com.dkd.manage.domain.Partner;
import com.dkd.manage.domain.Region;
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

    private Integer vmCount;

    private Region region;

    private Partner partner;
}
