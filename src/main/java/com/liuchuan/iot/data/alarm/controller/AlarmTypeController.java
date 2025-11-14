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
package com.liuchuan.iot.data.alarm.controller;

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
import com.liuchuan.iot.data.alarm.pojo.entity.AlarmTypeEntity;
import com.liuchuan.iot.data.alarm.pojo.vo.AlarmTypeVO;
import com.liuchuan.iot.data.alarm.excel.AlarmTypeExcel;
import com.liuchuan.iot.data.alarm.wrapper.AlarmTypeWrapper;
import com.liuchuan.iot.data.alarm.service.IAlarmTypeService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 报警类型 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("data/alarm/alarmType")
@Tag(name = "报警类型", description = "报警类型接口")
public class AlarmTypeController extends BladeController {

	private final IAlarmTypeService alarmTypeService;

	/**
	 * 报警类型 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入alarmType")
	public R<AlarmTypeVO> detail(AlarmTypeEntity alarmType) {
		AlarmTypeEntity detail = alarmTypeService.getOne(Condition.getQueryWrapper(alarmType));
		return R.data(AlarmTypeWrapper.build().entityVO(detail));
	}
	/**
	 * 报警类型 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入alarmType")
	public R<IPage<AlarmTypeVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> alarmType, Query query) {
		IPage<AlarmTypeEntity> pages = alarmTypeService.page(Condition.getPage(query), Condition.getQueryWrapper(alarmType, AlarmTypeEntity.class));
		return R.data(AlarmTypeWrapper.build().pageVO(pages));
	}

	/**
	 * 报警类型 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入alarmType")
	public R<IPage<AlarmTypeVO>> page(AlarmTypeVO alarmType, Query query) {
		IPage<AlarmTypeVO> pages = alarmTypeService.selectAlarmTypePage(Condition.getPage(query), alarmType);
		return R.data(pages);
	}

	/**
	 * 报警类型 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入alarmType")
	public R save(@Valid @RequestBody AlarmTypeEntity alarmType) {
		return R.status(alarmTypeService.save(alarmType));
	}

	/**
	 * 报警类型 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入alarmType")
	public R update(@Valid @RequestBody AlarmTypeEntity alarmType) {
		return R.status(alarmTypeService.updateById(alarmType));
	}

	/**
	 * 报警类型 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入alarmType")
	public R submit(@Valid @RequestBody AlarmTypeEntity alarmType) {
		return R.status(alarmTypeService.saveOrUpdate(alarmType));
	}

	/**
	 * 报警类型 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(alarmTypeService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-alarmType")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入alarmType")
	public void exportAlarmType(@Parameter(hidden = true) @RequestParam Map<String, Object> alarmType, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<AlarmTypeEntity> queryWrapper = Condition.getQueryWrapper(alarmType, AlarmTypeEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(AlarmType::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(AlarmTypeEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<AlarmTypeExcel> list = alarmTypeService.exportAlarmType(queryWrapper);
		ExcelUtil.export(response, "报警类型数据" + DateUtil.time(), "报警类型数据表", list, AlarmTypeExcel.class);
	}

}
