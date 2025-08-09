package com.dkd.manage.domain.dto;

import lombok.Data;

import java.util.List;

/**
 * @Classname taskDto
 * @Description
 * @Date 2025/8/9 21:44
 * @Created by Orion
 */

@Data
public class TaskDto {
    private String innerCode;

    private Integer createType;

    private Integer userId;

    private Integer assignorId;

    private Integer productTypeId;

    private String desc;

    private List<TaskDetailDto> details;
}
