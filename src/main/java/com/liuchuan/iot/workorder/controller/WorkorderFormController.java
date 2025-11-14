/**
 * BladeX Commercial License Agreement
 * Copyright (c) 2018-2099, https://bladex.cn. All rights reserved.
 * <p>
 * Use of this software is governed by the Commercial License Agreement
 * obtained after purchasing a license from BladeX.
 * <p>
 * 1. This software is for development use only under a valid license
 * from BladeX.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with BladeX.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * THIS SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from secondary or illegal development.
 * <p>
 * Author: Chill Zhuang (bladejava@qq.com)
 */
package com.liuchuan.iot.workorder.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import lombok.AllArgsConstructor;
import jakarta.validation.Valid;

import org.springblade.core.secure.BladeUser;
import org.springblade.core.secure.annotation.PreAuth;
import org.springblade.core.mp.support.Condition;
import org.springblade.core.mp.support.Query;
import org.springblade.core.tool.api.R;
import org.springblade.core.tool.utils.Func;
import org.springframework.web.bind.annotation.*;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.liuchuan.iot.workorder.pojo.entity.WorkorderFormEntity;
import com.liuchuan.iot.workorder.pojo.vo.WorkorderFormVO;
import com.liuchuan.iot.workorder.excel.WorkorderFormExcel;
import com.liuchuan.iot.workorder.wrapper.WorkorderFormWrapper;
import com.liuchuan.iot.workorder.service.IWorkorderFormService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 工单回填表单 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("workorder/workorderForm")
@Tag(name = "工单回填表单", description = "工单回填表单接口")
public class WorkorderFormController extends BladeController {

	private final IWorkorderFormService workorderFormService;

	/**
	 * 工单回填表单 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入workorderForm")
	public R<WorkorderFormVO> detail(WorkorderFormEntity workorderForm) {
		WorkorderFormEntity detail = workorderFormService.getOne(Condition.getQueryWrapper(workorderForm));
		return R.data(WorkorderFormWrapper.build().entityVO(detail));
	}
	/**
	 * 工单回填表单 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入workorderForm")
	public R<IPage<WorkorderFormVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> workorderForm, Query query) {
		IPage<WorkorderFormEntity> pages = workorderFormService.page(Condition.getPage(query), Condition.getQueryWrapper(workorderForm, WorkorderFormEntity.class));
		return R.data(WorkorderFormWrapper.build().pageVO(pages));
	}

	/**
	 * 工单回填表单 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入workorderForm")
	public R<IPage<WorkorderFormVO>> page(WorkorderFormVO workorderForm, Query query) {
		IPage<WorkorderFormVO> pages = workorderFormService.selectWorkorderFormPage(Condition.getPage(query), workorderForm);
		return R.data(pages);
	}

	/**
	 * 工单回填表单 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入workorderForm")
	public R save(@Valid @RequestBody WorkorderFormEntity workorderForm) {
		return R.status(workorderFormService.save(workorderForm));
	}

	/**
	 * 工单回填表单 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入workorderForm")
	public R update(@Valid @RequestBody WorkorderFormEntity workorderForm) {
		return R.status(workorderFormService.updateById(workorderForm));
	}

	/**
	 * 工单回填表单 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入workorderForm")
	public R submit(@Valid @RequestBody WorkorderFormEntity workorderForm) {
		return R.status(workorderFormService.saveOrUpdate(workorderForm));
	}

	/**
	 * 工单回填表单 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(workorderFormService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-workorderForm")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入workorderForm")
	public void exportWorkorderForm(@Parameter(hidden = true) @RequestParam Map<String, Object> workorderForm, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<WorkorderFormEntity> queryWrapper = Condition.getQueryWrapper(workorderForm, WorkorderFormEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(WorkorderForm::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(WorkorderFormEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<WorkorderFormExcel> list = workorderFormService.exportWorkorderForm(queryWrapper);
		ExcelUtil.export(response, "工单回填表单数据" + DateUtil.time(), "工单回填表单数据表", list, WorkorderFormExcel.class);
	}

}
