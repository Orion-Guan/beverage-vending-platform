package com.dkd.manage.controller;

import com.dkd.common.annotation.Log;
import com.dkd.common.constant.DkdContants;
import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.common.enums.BusinessType;
import com.dkd.common.utils.poi.ExcelUtil;
import com.dkd.manage.domain.Emp;
import com.dkd.manage.domain.VendingMachine;
import com.dkd.manage.service.IEmpService;
import com.dkd.manage.service.IVendingMachineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 员工列表Controller
 * 
 * @author Orion
 * @date 2025-06-03
 */
@RestController
@RequestMapping("/manage/emp")
public class EmpController extends BaseController
{
    @Autowired
    private IEmpService empService;

    @Autowired
    private IVendingMachineService machineService;

    /**
     * 查询员工列表列表
     */
    @PreAuthorize("@ss.hasPermi('manage:emp:list')")
    @GetMapping("/list")
    public TableDataInfo list(Emp emp)
    {
        startPage();
        List<Emp> list = empService.selectEmpList(emp);
        return getDataTable(list);
    }

    /**
     * 导出员工列表列表
     */
    @PreAuthorize("@ss.hasPermi('manage:emp:export')")
    @Log(title = "员工列表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Emp emp)
    {
        List<Emp> list = empService.selectEmpList(emp);
        ExcelUtil<Emp> util = new ExcelUtil<Emp>(Emp.class);
        util.exportExcel(response, list, "员工列表数据");
    }

    /**
     * 获取员工列表详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:emp:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(empService.selectEmpById(id));
    }

    /**
     * 新增员工列表
     */
    @PreAuthorize("@ss.hasPermi('manage:emp:add')")
    @Log(title = "员工列表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Emp emp)
    {
        return toAjax(empService.insertEmp(emp));
    }

    /**
     * 修改员工列表
     */
    @PreAuthorize("@ss.hasPermi('manage:emp:edit')")
    @Log(title = "员工列表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Emp emp)
    {
        return toAjax(empService.updateEmp(emp));
    }

    /**
     * 删除员工列表
     */
    @PreAuthorize("@ss.hasPermi('manage:emp:remove')")
    @Log(title = "员工列表", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(empService.deleteEmpByIds(ids));
    }


    /**
     * 查询负责该设备的运营人员
     * 1、根据设备编码获取查询设备表获取到设备详情，从而获取设备所属区域id
     * 2、然后根据区域ID查询员工表，获取该区域下所处员工
     * 3、筛选出运营人员、启用状态的员工列表并返回
     * @param innerCode
     * @return
     */
    @PreAuthorize("@ss.hasPermi('manage:emp:list')")
    @GetMapping("businessList/{innerCode}")
    public AjaxResult getEmpList(@PathVariable("innerCode") String innerCode){
        logger.info("获取设备对应的人员列表入参: {}",innerCode);

        //获取设备的信息从而拿到设备所处区域
        VendingMachine vendingMachine = machineService.selectVendingMachineByCode(innerCode);
        if(vendingMachine == null){
            return error("无此设备");
        }

        //根据设备中的区域id查询员工表获取其区域下的员工、并且是运营人员、启用状态
        Emp emp = new Emp();
        emp.setRegionId(vendingMachine.getRegionId());
        emp.setRoleCode(DkdContants.ROLE_CODE_BUSINESS);
        emp.setStatus(DkdContants.EMP_STATUS_NORMAL);
        return success(empService.selectEmpList(emp));
    }

    /**
     * 获取负责该设备的运维人员
     * 1、根据设备编码获取查询设备表获取到设备详情，从而获取设备所属区域id
     * 2、然后根据区域ID查询员工表，获取该区域下所处员工
     * 3、筛选出运维人员、启用状态的员工列表并返回
     * @param vmCode
     * @return
     */
    @PreAuthorize("@ss.hasPermi('manage:emp:list')")
    @GetMapping("/operationList/{vmCode}")
    public AjaxResult getOperationList(@PathVariable("vmCode") String vmCode){
       logger.info("查询运维工单列表接口入参: {}",vmCode);
       //获取设备信息
        VendingMachine vendingMachine = machineService.selectVendingMachineByCode(vmCode);
        if (vendingMachine == null){
            return AjaxResult.error("设备不存在");
        }

        //获取负责该设备区域下的运维人员
        Emp emp = new Emp();
        emp.setRegionId(vendingMachine.getRegionId());
        emp.setRoleCode(DkdContants.ROLE_CODE_OPERATOR);
        emp.setStatus(DkdContants.EMP_STATUS_NORMAL);
        return AjaxResult.success(empService.selectEmpList(emp));
    }

}
