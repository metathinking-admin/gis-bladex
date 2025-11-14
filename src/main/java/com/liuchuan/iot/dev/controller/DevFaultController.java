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
package com.liuchuan.iot.dev.controller;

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
import com.liuchuan.iot.dev.pojo.entity.DevFaultEntity;
import com.liuchuan.iot.dev.pojo.vo.DevFaultVO;
import com.liuchuan.iot.dev.excel.DevFaultExcel;
import com.liuchuan.iot.dev.wrapper.DevFaultWrapper;
import com.liuchuan.iot.dev.service.IDevFaultService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 设备故障信息 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("dev/devFault")
@Tag(name = "设备故障信息", description = "设备故障信息接口")
public class DevFaultController extends BladeController {

	private final IDevFaultService devFaultService;


	@GetMapping("/total")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devFault")
	public R<List<Map<String,Object>> > total() {
		QueryWrapper<DevFaultEntity> queryWrapper = new QueryWrapper<>();
		queryWrapper.select("count(*) as total,fault_name");
		queryWrapper.groupBy("fault_name");

		List<Map<String,Object>> rs=devFaultService.listMaps(queryWrapper);

		return R.data(rs);
	}

	/**
	 * 设备故障信息 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devFault")
	public R<DevFaultVO> detail(DevFaultEntity devFault) {
		DevFaultEntity detail = devFaultService.getOne(Condition.getQueryWrapper(devFault));
		return R.data(DevFaultWrapper.build().entityVO(detail));
	}
	/**
	 * 设备故障信息 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入devFault")
	public R<IPage<DevFaultVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> devFault, Query query) {
		IPage<DevFaultEntity> pages = devFaultService.page(Condition.getPage(query), Condition.getQueryWrapper(devFault, DevFaultEntity.class));
		return R.data(DevFaultWrapper.build().pageVO(pages));
	}

	/**
	 * 设备故障信息 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入devFault")
	public R<IPage<DevFaultVO>> page(DevFaultVO devFault, Query query) {
		IPage<DevFaultVO> pages = devFaultService.selectDevFaultPage(Condition.getPage(query), devFault);
		return R.data(pages);
	}

	/**
	 * 设备故障信息 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入devFault")
	public R save(@Valid @RequestBody DevFaultEntity devFault) {
		return R.status(devFaultService.save(devFault));
	}

	/**
	 * 设备故障信息 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入devFault")
	public R update(@Valid @RequestBody DevFaultEntity devFault) {
		return R.status(devFaultService.updateById(devFault));
	}

	/**
	 * 设备故障信息 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入devFault")
	public R submit(@Valid @RequestBody DevFaultEntity devFault) {
		return R.status(devFaultService.saveOrUpdate(devFault));
	}

	/**
	 * 设备故障信息 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(devFaultService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-devFault")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入devFault")
	public void exportDevFault(@Parameter(hidden = true) @RequestParam Map<String, Object> devFault, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<DevFaultEntity> queryWrapper = Condition.getQueryWrapper(devFault, DevFaultEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(DevFault::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(DevFaultEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<DevFaultExcel> list = devFaultService.exportDevFault(queryWrapper);
		ExcelUtil.export(response, "设备故障信息数据" + DateUtil.time(), "设备故障信息数据表", list, DevFaultExcel.class);
	}

}
