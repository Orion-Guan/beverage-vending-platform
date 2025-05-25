package com.dkd.manage.domain.vo;

import com.dkd.manage.domain.Region;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Classname RegionVo
 * @Description
 * @Date 2025/5/25 0:09
 * @Created by Orion
 */

@EqualsAndHashCode(callSuper = true)
@Data
public class RegionVo extends Region {
    private Integer nodeCount;
}
