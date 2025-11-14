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
import com.liuchuan.iot.data.alarm.pojo.entity.AlarmTotalEntity;
import com.liuchuan.iot.data.alarm.pojo.vo.AlarmTotalVO;
import com.liuchuan.iot.data.alarm.excel.AlarmTotalExcel;
import com.liuchuan.iot.data.alarm.wrapper.AlarmTotalWrapper;
import com.liuchuan.iot.data.alarm.service.IAlarmTotalService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 报警统计 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("data/alarm/alarmTotal")
@Tag(name = "报警统计", description = "报警统计接口")
public class AlarmTotalController extends BladeController {

	private final IAlarmTotalService alarmTotalService;

	/**
	 * 报警统计 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入alarmTotal")
	public R<AlarmTotalVO> detail(AlarmTotalEntity alarmTotal) {
		AlarmTotalEntity detail = alarmTotalService.getOne(Condition.getQueryWrapper(alarmTotal));
		return R.data(AlarmTotalWrapper.build().entityVO(detail));
	}
	/**
	 * 报警统计 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入alarmTotal")
	public R<IPage<AlarmTotalVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> alarmTotal, Query query) {
		IPage<AlarmTotalEntity> pages = alarmTotalService.page(Condition.getPage(query), Condition.getQueryWrapper(alarmTotal, AlarmTotalEntity.class));
		return R.data(AlarmTotalWrapper.build().pageVO(pages));
	}

	/**
	 * 报警统计 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入alarmTotal")
	public R<IPage<AlarmTotalVO>> page(AlarmTotalVO alarmTotal, Query query) {
		IPage<AlarmTotalVO> pages = alarmTotalService.selectAlarmTotalPage(Condition.getPage(query), alarmTotal);
		return R.data(pages);
	}

	/**
	 * 报警统计 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入alarmTotal")
	public R save(@Valid @RequestBody AlarmTotalEntity alarmTotal) {
		return R.status(alarmTotalService.save(alarmTotal));
	}

	/**
	 * 报警统计 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入alarmTotal")
	public R update(@Valid @RequestBody AlarmTotalEntity alarmTotal) {
		return R.status(alarmTotalService.updateById(alarmTotal));
	}

	/**
	 * 报警统计 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入alarmTotal")
	public R submit(@Valid @RequestBody AlarmTotalEntity alarmTotal) {
		return R.status(alarmTotalService.saveOrUpdate(alarmTotal));
	}

	/**
	 * 报警统计 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(alarmTotalService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-alarmTotal")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入alarmTotal")
	public void exportAlarmTotal(@Parameter(hidden = true) @RequestParam Map<String, Object> alarmTotal, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<AlarmTotalEntity> queryWrapper = Condition.getQueryWrapper(alarmTotal, AlarmTotalEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(AlarmTotal::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(AlarmTotalEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<AlarmTotalExcel> list = alarmTotalService.exportAlarmTotal(queryWrapper);
		ExcelUtil.export(response, "报警统计数据" + DateUtil.time(), "报警统计数据表", list, AlarmTotalExcel.class);
	}

}
