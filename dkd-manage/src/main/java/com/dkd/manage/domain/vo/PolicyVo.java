package com.dkd.manage.domain.vo;

import com.dkd.manage.domain.Policy;
import com.dkd.manage.domain.VendingMachine;
import lombok.*;

import java.util.List;

/**
 * @Classname PolicyVo
 * @Description
 * @Date 2025/7/6 10:09
 * @Created by Orion
 */

@Data
@EqualsAndHashCode(callSuper=true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PolicyVo extends Policy {
    private List<VendingMachine> vmList;
}
