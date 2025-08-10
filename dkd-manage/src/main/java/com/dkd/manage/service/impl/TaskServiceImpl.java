package com.dkd.manage.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.dkd.common.constant.DkdContants;
import com.dkd.common.exception.ServiceException;
import com.dkd.common.utils.DateUtils;
import com.dkd.manage.domain.Emp;
import com.dkd.manage.domain.Task;
import com.dkd.manage.domain.TaskDetails;
import com.dkd.manage.domain.VendingMachine;
import com.dkd.manage.domain.dto.TaskDto;
import com.dkd.manage.domain.vo.TaskVo;
import com.dkd.manage.mapper.EmpMapper;
import com.dkd.manage.mapper.TaskDetailsMapper;
import com.dkd.manage.mapper.TaskMapper;
import com.dkd.manage.mapper.VendingMachineMapper;
import com.dkd.manage.service.ITaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 工单Service业务层处理
 *
 * @author Orion.Guan
 * @date 2025-07-20
 */
@Service
public class TaskServiceImpl implements ITaskService {
    @Autowired
    private TaskMapper taskMapper;

    @Autowired
    private VendingMachineMapper vendingMachineMapper;

    @Resource
    private EmpMapper empMapper;

    @Resource
    private RedisTemplate redisTemplate;

    @Resource
    private TaskDetailsMapper taskDetailsMapper;
    /**
     * 查询工单
     *
     * @param taskId 工单主键
     * @return 工单
     */
    @Override
    public Task selectTaskByTaskId(Long taskId) {
        return taskMapper.selectTaskByTaskId(taskId);
    }

    /**
     * 查询工单列表
     *
     * @param task 工单
     * @return 工单
     */
    @Override
    public List<Task> selectTaskList(Task task) {
        return taskMapper.selectTaskList(task);
    }

    /**
     * 新增工单
     * @param task 工单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertTask(TaskDto task) {
        //效验设备是否存在，不存在则抛出异常
        VendingMachine vendingMachine = vendingMachineMapper.selectVendingMachineByCode(task.getInnerCode());
        if (vendingMachine == null) {
            throw new ServiceException("售货机不存在,无法创建工单");
        }

        //工单类型和售货机状态校验
        checkTaskTypeAndVmStatus(task, vendingMachine);

        //系统中存在执行中的同类型工单则不允许创建工单
        Task task1 = new Task();
        task1.setInnerCode(task.getInnerCode());
        task1.setProductTypeId(task.getProductTypeId().longValue());
        task1.setTaskStatus(DkdContants.TASK_STATUS_PROGRESS);
        List<Task> tasks = taskMapper.selectTaskList(task1);
        if(!CollectionUtils.isEmpty(tasks)){
            throw new ServiceException("此种类型的工单系统中已存在，请误重复创建");
        }

        //系统中执行人不存在则不允许创建工单
        Emp emp = empMapper.selectEmpById(task.getUserId().longValue());
        if(null == emp){
            throw new ServiceException("系统中无此运维或运营人员，无法创建工单");
        }

        //设备与执行人所处区域不一致不允许创建工单
        if(!emp.getRegionId().equals(vendingMachine.getRegionId())){
            throw new ServiceException("售货机所在区域无此运维或运营人员负责，工单创建失败");
        }

        //补货工单详情为空则创建工单失败
        if(task.getProductTypeId().equals(DkdContants.TASK_TYPE_SUPPLY.intValue()) && task.getDetails().isEmpty()){
            throw new ServiceException("补货工单详情为空，无法创建工单");
        }

        //保存工单数据
        Task saveTask = BeanUtil.copyProperties(task, Task.class);
        saveTask.setTaskCode(generateTaskCodeByDate());
        saveTask.setTaskStatus(DkdContants.TASK_STATUS_CREATE);
        saveTask.setUserName(emp.getUserName());
        saveTask.setRegionId(vendingMachine.getRegionId());
        saveTask.setAddr(vendingMachine.getAddr());
        saveTask.setCreateTime(DateUtils.getNowDate());
        int rows = taskMapper.insertTask(saveTask);

        //保存补货工单数据
        if(!CollectionUtils.isEmpty(task.getDetails())){
            List<TaskDetails> taskDetailsList = task.getDetails().stream().map(taskDetail -> {
                TaskDetails taskDetails = BeanUtil.copyProperties(taskDetail, TaskDetails.class);
                taskDetails.setTaskId(saveTask.getTaskId());
                return taskDetails;
            }).collect(Collectors.toList());
            int i = taskDetailsMapper.addTaskDetails(taskDetailsList);
        }
        return rows;
    }


    /**
     * 工单编号生成
     * @return
     */
    private String generateTaskCodeByDate(){
        String date = DateUtils.parseDateToStr("yyyyMMdd", new Date());
        if(redisTemplate.opsForValue().getOperations().hasKey(getClass().getTypeName()+'.'+date)){
            redisTemplate.opsForValue().increment(getClass().getTypeName()+'.'+date);
        }
        redisTemplate.opsForValue().setIfAbsent(getClass().getTypeName()+'.'+date,1,1L, TimeUnit.DAYS);
        return date+ StrUtil.padPre(redisTemplate.opsForValue().get(getClass().getTypeName()+'.'+date).toString(),4,'0');
    }

    /**
     * 工单类型和售货机状态校验
     *
     * @param task
     * @param vendingMachine
     */
    private static void checkTaskTypeAndVmStatus(TaskDto task, VendingMachine vendingMachine) {
        //效验售货机状态和工单类型是否符合逻辑
        if (task.getProductTypeId().equals(DkdContants.TASK_TYPE_DEPLOY.intValue()) && vendingMachine.getVmStatus().equals(DkdContants.VM_STATUS_RUNNING)) {
            throw new ServiceException("售货机运行中，无法创建投放工单");
        }
        if (task.getProductTypeId().equals(DkdContants.TASK_TYPE_REPAIR.intValue()) && !vendingMachine.getVmStatus().equals(DkdContants.VM_STATUS_RUNNING)) {
            throw new ServiceException("售后机未运行，无法创建维修工单");
        }
        if (task.getProductTypeId().equals(DkdContants.TASK_TYPE_REVOKE.intValue()) && !vendingMachine.getVmStatus().equals(DkdContants.VM_STATUS_RUNNING)) {
            throw new ServiceException("售后机未运行，无法创建撤机工单");
        }
        if (task.getProductTypeId().equals(DkdContants.TASK_TYPE_SUPPLY.intValue()) && !vendingMachine.getVmStatus().equals(DkdContants.VM_STATUS_RUNNING)) {
            throw new ServiceException("售后机未运行，无法创建补货工单");
        }
    }

    /**
     * 修改工单
     *
     * @param task 工单
     * @return 结果
     */
    @Override
    public int updateTask(Task task) {
        task.setUpdateTime(DateUtils.getNowDate());
        return taskMapper.updateTask(task);
    }

    /**
     * 批量删除工单
     *
     * @param taskIds 需要删除的工单主键
     * @return 结果
     */
    @Override
    public int deleteTaskByTaskIds(Long[] taskIds) {
        return taskMapper.deleteTaskByTaskIds(taskIds);
    }

    /**
     * 删除工单信息
     *
     * @param taskId 工单主键
     * @return 结果
     */
    @Override
    public int deleteTaskByTaskId(Long taskId) {
        return taskMapper.deleteTaskByTaskId(taskId);
    }

    /**
     * 工单分页查询
     **/
    @Override
    public List<TaskVo> selectTaskVoList(Task task) {
        return taskMapper.selectTaskVoList(task);
    }

    /**
     * 取消工单
     * @param task
     * @return
     */
    @Override
    public int cancelTaskById(Task task) {
        //已完成或已取消的工单不能再次取消
        Task task1 = taskMapper.selectTaskByTaskId(task.getTaskId());
        if(null != task1 && task1.getTaskStatus().equals(DkdContants.TASK_STATUS_CANCEL)){
            throw new ServiceException("此工单已被取消，操作失败");
        } else if (null != task1 && task1.getTaskStatus().equals(DkdContants.TASK_STATUS_FINISH)) {
            throw new ServiceException("此工单已完成，操作失败");
        }else if (null == task1){
            throw new ServiceException("此工单不存在，操作失败");
        }

        //修改工单状态
        task.setTaskStatus(DkdContants.TASK_STATUS_CANCEL);
        task.setUpdateTime(DateUtils.getNowDate());
        return taskMapper.updateTask(task);
    }
}
