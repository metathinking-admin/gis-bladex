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
import com.liuchuan.iot.patrol.pojo.entity.PatrolDevsEntity;
import com.liuchuan.iot.patrol.pojo.vo.PatrolDevsVO;
import com.liuchuan.iot.patrol.excel.PatrolDevsExcel;
import com.liuchuan.iot.patrol.wrapper.PatrolDevsWrapper;
import com.liuchuan.iot.patrol.service.IPatrolDevsService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 巡检计划设备 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("patrol/patrolDevs")
@Tag(name = "巡检计划设备", description = "巡检计划设备接口")
public class PatrolDevsController extends BladeController {

	private final IPatrolDevsService patrolDevsService;

	/**
	 * 巡检计划设备 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入patrolDevs")
	public R<PatrolDevsVO> detail(PatrolDevsEntity patrolDevs) {
		PatrolDevsEntity detail = patrolDevsService.getOne(Condition.getQueryWrapper(patrolDevs));
		return R.data(PatrolDevsWrapper.build().entityVO(detail));
	}
	/**
	 * 巡检计划设备 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入patrolDevs")
	public R<IPage<PatrolDevsVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> patrolDevs, Query query) {
		IPage<PatrolDevsEntity> pages = patrolDevsService.page(Condition.getPage(query), Condition.getQueryWrapper(patrolDevs, PatrolDevsEntity.class));
		return R.data(PatrolDevsWrapper.build().pageVO(pages));
	}

	/**
	 * 巡检计划设备 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入patrolDevs")
	public R<IPage<PatrolDevsVO>> page(PatrolDevsVO patrolDevs, Query query) {
		IPage<PatrolDevsVO> pages = patrolDevsService.selectPatrolDevsPage(Condition.getPage(query), patrolDevs);
		return R.data(pages);
	}

	/**
	 * 巡检计划设备 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入patrolDevs")
	public R save(@Valid @RequestBody PatrolDevsEntity patrolDevs) {
		return R.status(patrolDevsService.save(patrolDevs));
	}

	/**
	 * 巡检计划设备 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入patrolDevs")
	public R update(@Valid @RequestBody PatrolDevsEntity patrolDevs) {
		return R.status(patrolDevsService.updateById(patrolDevs));
	}

	/**
	 * 巡检计划设备 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入patrolDevs")
	public R submit(@Valid @RequestBody PatrolDevsEntity patrolDevs) {
		return R.status(patrolDevsService.saveOrUpdate(patrolDevs));
	}

	/**
	 * 巡检计划设备 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(patrolDevsService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-patrolDevs")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入patrolDevs")
	public void exportPatrolDevs(@Parameter(hidden = true) @RequestParam Map<String, Object> patrolDevs, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<PatrolDevsEntity> queryWrapper = Condition.getQueryWrapper(patrolDevs, PatrolDevsEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(PatrolDevs::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(PatrolDevsEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<PatrolDevsExcel> list = patrolDevsService.exportPatrolDevs(queryWrapper);
		ExcelUtil.export(response, "巡检计划设备数据" + DateUtil.time(), "巡检计划设备数据表", list, PatrolDevsExcel.class);
	}

}
