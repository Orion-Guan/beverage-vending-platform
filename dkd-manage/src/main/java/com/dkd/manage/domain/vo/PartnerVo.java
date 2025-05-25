package com.dkd.manage.domain.vo;

import com.dkd.manage.domain.Partner;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Classname PartnerVo
 * @Description
 * @Date 2025/5/25 18:19
 * @Created by Orion
 */
@Data
@EqualsAndHashCode(callSuper = true)
public  class PartnerVo extends Partner {
    //点位数
    private Integer nodeCount;
}
