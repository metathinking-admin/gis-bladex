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
import com.liuchuan.iot.dev.pojo.entity.DevNearInfoEntity;
import com.liuchuan.iot.dev.pojo.vo.DevNearInfoVO;
import com.liuchuan.iot.dev.excel.DevNearInfoExcel;
import com.liuchuan.iot.dev.wrapper.DevNearInfoWrapper;
import com.liuchuan.iot.dev.service.IDevNearInfoService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 设备最近信息 控制器
 *
 * @author LiuChuan
 * @since 2024-08-24
 */
@RestController
@AllArgsConstructor
@RequestMapping("dev/devNearInfo")
@Tag(name = "设备最近信息", description = "设备最近信息接口")
public class DevNearInfoController extends BladeController {

	private final IDevNearInfoService devNearInfoService;

	/**
	 * 设备最近信息 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devNearInfo")
	public R<DevNearInfoVO> detail(DevNearInfoEntity devNearInfo) {
		DevNearInfoEntity detail = devNearInfoService.getOne(Condition.getQueryWrapper(devNearInfo));
		return R.data(DevNearInfoWrapper.build().entityVO(detail));
	}
	/**
	 * 设备最近信息 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入devNearInfo")
	public R<IPage<DevNearInfoVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> devNearInfo, Query query) {
		IPage<DevNearInfoEntity> pages = devNearInfoService.page(Condition.getPage(query), Condition.getQueryWrapper(devNearInfo, DevNearInfoEntity.class));
		return R.data(DevNearInfoWrapper.build().pageVO(pages));
	}

	/**
	 * 设备最近信息 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入devNearInfo")
	public R<IPage<DevNearInfoVO>> page(DevNearInfoVO devNearInfo, Query query) {
		IPage<DevNearInfoVO> pages = devNearInfoService.selectDevNearInfoPage(Condition.getPage(query), devNearInfo);
		return R.data(pages);
	}

	/**
	 * 设备最近信息 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入devNearInfo")
	public R save(@Valid @RequestBody DevNearInfoEntity devNearInfo) {
		return R.status(devNearInfoService.save(devNearInfo));
	}

	/**
	 * 设备最近信息 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入devNearInfo")
	public R update(@Valid @RequestBody DevNearInfoEntity devNearInfo) {
		return R.status(devNearInfoService.updateById(devNearInfo));
	}

	/**
	 * 设备最近信息 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入devNearInfo")
	public R submit(@Valid @RequestBody DevNearInfoEntity devNearInfo) {
		return R.status(devNearInfoService.saveOrUpdate(devNearInfo));
	}

	/**
	 * 设备最近信息 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(devNearInfoService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-devNearInfo")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入devNearInfo")
	public void exportDevNearInfo(@Parameter(hidden = true) @RequestParam Map<String, Object> devNearInfo, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<DevNearInfoEntity> queryWrapper = Condition.getQueryWrapper(devNearInfo, DevNearInfoEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(DevNearInfo::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(DevNearInfoEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<DevNearInfoExcel> list = devNearInfoService.exportDevNearInfo(queryWrapper);
		ExcelUtil.export(response, "设备最近信息数据" + DateUtil.time(), "设备最近信息数据表", list, DevNearInfoExcel.class);
	}

}
