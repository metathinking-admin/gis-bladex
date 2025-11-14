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
import com.liuchuan.iot.dev.pojo.entity.DevFuncEntity;
import com.liuchuan.iot.dev.pojo.vo.DevFuncVO;
import com.liuchuan.iot.dev.excel.DevFuncExcel;
import com.liuchuan.iot.dev.wrapper.DevFuncWrapper;
import com.liuchuan.iot.dev.service.IDevFuncService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 设备功能 控制器
 *
 * @author LiuChuan
 * @since 2024-08-09
 */
@RestController
@AllArgsConstructor
@RequestMapping("dev/devFunc")
@Tag(name = "设备功能", description = "设备功能接口")
public class DevFuncController extends BladeController {

	private final IDevFuncService devFuncService;

	/**
	 * 设备功能 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devFunc")
	public R<DevFuncVO> detail(DevFuncEntity devFunc) {
		DevFuncEntity detail = devFuncService.getOne(Condition.getQueryWrapper(devFunc));
		return R.data(DevFuncWrapper.build().entityVO(detail));
	}
	/**
	 * 设备功能 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入devFunc")
	public R<IPage<DevFuncVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> devFunc, Query query) {
		IPage<DevFuncEntity> pages = devFuncService.page(Condition.getPage(query), Condition.getQueryWrapper(devFunc, DevFuncEntity.class));
		return R.data(DevFuncWrapper.build().pageVO(pages));
	}

	/**
	 * 设备功能 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入devFunc")
	public R<IPage<DevFuncVO>> page(DevFuncVO devFunc, Query query) {
		IPage<DevFuncVO> pages = devFuncService.selectDevFuncPage(Condition.getPage(query), devFunc);
		return R.data(pages);
	}

	/**
	 * 设备功能 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入devFunc")
	public R save(@Valid @RequestBody DevFuncEntity devFunc) {
		return R.status(devFuncService.save(devFunc));
	}

	/**
	 * 设备功能 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入devFunc")
	public R update(@Valid @RequestBody DevFuncEntity devFunc) {
		return R.status(devFuncService.updateById(devFunc));
	}

	/**
	 * 设备功能 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入devFunc")
	public R submit(@Valid @RequestBody DevFuncEntity devFunc) {
		return R.status(devFuncService.saveOrUpdate(devFunc));
	}

	/**
	 * 设备功能 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(devFuncService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-devFunc")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入devFunc")
	public void exportDevFunc(@Parameter(hidden = true) @RequestParam Map<String, Object> devFunc, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<DevFuncEntity> queryWrapper = Condition.getQueryWrapper(devFunc, DevFuncEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(DevFunc::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(DevFuncEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<DevFuncExcel> list = devFuncService.exportDevFunc(queryWrapper);
		ExcelUtil.export(response, "设备功能数据" + DateUtil.time(), "设备功能数据表", list, DevFuncExcel.class);
	}

}
