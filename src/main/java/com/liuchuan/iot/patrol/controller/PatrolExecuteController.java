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
package com.liuchuan.iot.patrol.controller;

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
import com.liuchuan.iot.patrol.pojo.entity.PatrolExecuteEntity;
import com.liuchuan.iot.patrol.pojo.vo.PatrolExecuteVO;
import com.liuchuan.iot.patrol.excel.PatrolExecuteExcel;
import com.liuchuan.iot.patrol.wrapper.PatrolExecuteWrapper;
import com.liuchuan.iot.patrol.service.IPatrolExecuteService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 巡检执行记录 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("patrol/patrolExecute")
@Tag(name = "巡检执行记录", description = "巡检执行记录接口")
public class PatrolExecuteController extends BladeController {

	private final IPatrolExecuteService patrolExecuteService;

	/**
	 * 巡检执行记录 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入patrolExecute")
	public R<PatrolExecuteVO> detail(PatrolExecuteEntity patrolExecute) {
		PatrolExecuteEntity detail = patrolExecuteService.getOne(Condition.getQueryWrapper(patrolExecute));
		return R.data(PatrolExecuteWrapper.build().entityVO(detail));
	}
	/**
	 * 巡检执行记录 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入patrolExecute")
	public R<IPage<PatrolExecuteVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> patrolExecute, Query query) {
		IPage<PatrolExecuteEntity> pages = patrolExecuteService.page(Condition.getPage(query), Condition.getQueryWrapper(patrolExecute, PatrolExecuteEntity.class));
		return R.data(PatrolExecuteWrapper.build().pageVO(pages));
	}

	/**
	 * 巡检执行记录 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入patrolExecute")
	public R<IPage<PatrolExecuteVO>> page(PatrolExecuteVO patrolExecute, Query query) {
		IPage<PatrolExecuteVO> pages = patrolExecuteService.selectPatrolExecutePage(Condition.getPage(query), patrolExecute);
		return R.data(pages);
	}

	/**
	 * 巡检执行记录 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入patrolExecute")
	public R save(@Valid @RequestBody PatrolExecuteEntity patrolExecute) {
		return R.status(patrolExecuteService.save(patrolExecute));
	}

	/**
	 * 巡检执行记录 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入patrolExecute")
	public R update(@Valid @RequestBody PatrolExecuteEntity patrolExecute) {
		return R.status(patrolExecuteService.updateById(patrolExecute));
	}

	/**
	 * 巡检执行记录 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入patrolExecute")
	public R submit(@Valid @RequestBody PatrolExecuteEntity patrolExecute) {
		return R.status(patrolExecuteService.saveOrUpdate(patrolExecute));
	}

	/**
	 * 巡检执行记录 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(patrolExecuteService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-patrolExecute")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入patrolExecute")
	public void exportPatrolExecute(@Parameter(hidden = true) @RequestParam Map<String, Object> patrolExecute, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<PatrolExecuteEntity> queryWrapper = Condition.getQueryWrapper(patrolExecute, PatrolExecuteEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(PatrolExecute::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(PatrolExecuteEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<PatrolExecuteExcel> list = patrolExecuteService.exportPatrolExecute(queryWrapper);
		ExcelUtil.export(response, "巡检执行记录数据" + DateUtil.time(), "巡检执行记录数据表", list, PatrolExecuteExcel.class);
	}

}
