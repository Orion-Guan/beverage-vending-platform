package com.dkd.manage.domain.vo;

import com.dkd.manage.domain.Channel;
import com.dkd.manage.domain.Sku;
import lombok.*;

/**
 * @Classname ChannelVo
 * @Description
 * @Date 2025/7/20 3:20
 * @Created by Orion
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChannelVo extends Channel {

    Sku sku;
}
