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
import com.liuchuan.iot.dev.pojo.entity.DevCsEntity;
import com.liuchuan.iot.dev.pojo.vo.DevCsVO;
import com.liuchuan.iot.dev.excel.DevCsExcel;
import com.liuchuan.iot.dev.wrapper.DevCsWrapper;
import com.liuchuan.iot.dev.service.IDevCsService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 设备厂商 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("dev/devCs")
@Tag(name = "设备厂商", description = "设备厂商接口")
public class DevCsController extends BladeController {

	private final IDevCsService devCsService;

	@GetMapping("/listAll")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "", description  = "")
	public R<List<DevCsEntity>> listAll() {
		List<DevCsEntity> list=devCsService.list(new QueryWrapper<>());
		return R.data(list);
	}

	/**
	 * 设备厂商 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devCs")
	public R<DevCsVO> detail(DevCsEntity devCs) {
		DevCsEntity detail = devCsService.getOne(Condition.getQueryWrapper(devCs));
		return R.data(DevCsWrapper.build().entityVO(detail));
	}
	/**
	 * 设备厂商 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入devCs")
	public R<IPage<DevCsVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> devCs, Query query) {
		IPage<DevCsEntity> pages = devCsService.page(Condition.getPage(query), Condition.getQueryWrapper(devCs, DevCsEntity.class));
		return R.data(DevCsWrapper.build().pageVO(pages));
	}

	/**
	 * 设备厂商 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入devCs")
	public R<IPage<DevCsVO>> page(DevCsVO devCs, Query query) {
		IPage<DevCsVO> pages = devCsService.selectDevCsPage(Condition.getPage(query), devCs);
		return R.data(pages);
	}

	/**
	 * 设备厂商 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入devCs")
	public R save(@Valid @RequestBody DevCsEntity devCs) {
		return R.status(devCsService.save(devCs));
	}

	/**
	 * 设备厂商 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入devCs")
	public R update(@Valid @RequestBody DevCsEntity devCs) {
		return R.status(devCsService.updateById(devCs));
	}

	/**
	 * 设备厂商 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入devCs")
	public R submit(@Valid @RequestBody DevCsEntity devCs) {
		return R.status(devCsService.saveOrUpdate(devCs));
	}

	/**
	 * 设备厂商 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(devCsService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-devCs")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入devCs")
	public void exportDevCs(@Parameter(hidden = true) @RequestParam Map<String, Object> devCs, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<DevCsEntity> queryWrapper = Condition.getQueryWrapper(devCs, DevCsEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(DevCs::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(DevCsEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<DevCsExcel> list = devCsService.exportDevCs(queryWrapper);
		ExcelUtil.export(response, "设备厂商数据" + DateUtil.time(), "设备厂商数据表", list, DevCsExcel.class);
	}

}
