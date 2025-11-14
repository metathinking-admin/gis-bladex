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
import com.liuchuan.iot.workorder.pojo.entity.WorkorderLogEntity;
import com.liuchuan.iot.workorder.pojo.vo.WorkorderLogVO;
import com.liuchuan.iot.workorder.excel.WorkorderLogExcel;
import com.liuchuan.iot.workorder.wrapper.WorkorderLogWrapper;
import com.liuchuan.iot.workorder.service.IWorkorderLogService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 工单日志 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("workorder/workorderLog")
@Tag(name = "工单日志", description = "工单日志接口")
public class WorkorderLogController extends BladeController {

	private final IWorkorderLogService workorderLogService;

	/**
	 * 工单日志 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入workorderLog")
	public R<WorkorderLogVO> detail(WorkorderLogEntity workorderLog) {
		WorkorderLogEntity detail = workorderLogService.getOne(Condition.getQueryWrapper(workorderLog));
		return R.data(WorkorderLogWrapper.build().entityVO(detail));
	}
	/**
	 * 工单日志 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入workorderLog")
	public R<IPage<WorkorderLogVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> workorderLog, Query query) {
		IPage<WorkorderLogEntity> pages = workorderLogService.page(Condition.getPage(query), Condition.getQueryWrapper(workorderLog, WorkorderLogEntity.class));
		return R.data(WorkorderLogWrapper.build().pageVO(pages));
	}

	/**
	 * 工单日志 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入workorderLog")
	public R<IPage<WorkorderLogVO>> page(WorkorderLogVO workorderLog, Query query) {
		IPage<WorkorderLogVO> pages = workorderLogService.selectWorkorderLogPage(Condition.getPage(query), workorderLog);
		return R.data(pages);
	}

	/**
	 * 工单日志 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入workorderLog")
	public R save(@Valid @RequestBody WorkorderLogEntity workorderLog) {
		return R.status(workorderLogService.save(workorderLog));
	}

	/**
	 * 工单日志 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入workorderLog")
	public R update(@Valid @RequestBody WorkorderLogEntity workorderLog) {
		return R.status(workorderLogService.updateById(workorderLog));
	}

	/**
	 * 工单日志 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入workorderLog")
	public R submit(@Valid @RequestBody WorkorderLogEntity workorderLog) {
		return R.status(workorderLogService.saveOrUpdate(workorderLog));
	}

	/**
	 * 工单日志 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(workorderLogService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-workorderLog")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入workorderLog")
	public void exportWorkorderLog(@Parameter(hidden = true) @RequestParam Map<String, Object> workorderLog, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<WorkorderLogEntity> queryWrapper = Condition.getQueryWrapper(workorderLog, WorkorderLogEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(WorkorderLog::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(WorkorderLogEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<WorkorderLogExcel> list = workorderLogService.exportWorkorderLog(queryWrapper);
		ExcelUtil.export(response, "工单日志数据" + DateUtil.time(), "工单日志数据表", list, WorkorderLogExcel.class);
	}

}
