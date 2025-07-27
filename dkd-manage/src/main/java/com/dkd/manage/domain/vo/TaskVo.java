package com.dkd.manage.domain.vo;

import com.dkd.manage.domain.Task;
import com.dkd.manage.domain.TaskType;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Classname TaskTypeVo
 * @Description
 * @Date 2025/7/28 2:55
 * @Created by Orion
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class TaskVo extends Task {
    //对一
    private TaskType taskType;
}
