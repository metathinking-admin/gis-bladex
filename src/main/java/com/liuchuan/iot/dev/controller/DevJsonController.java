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
import com.liuchuan.iot.dev.pojo.entity.DevJsonEntity;
import com.liuchuan.iot.dev.pojo.vo.DevJsonVO;
import com.liuchuan.iot.dev.excel.DevJsonExcel;
import com.liuchuan.iot.dev.wrapper.DevJsonWrapper;
import com.liuchuan.iot.dev.service.IDevJsonService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 设备JSON 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("dev/devJson")
@Tag(name = "设备JSON", description = "设备JSON接口")
public class DevJsonController extends BladeController {

	private final IDevJsonService devJsonService;

	/**
	 * 设备JSON 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devJson")
	public R<DevJsonVO> detail(DevJsonEntity devJson) {
		DevJsonEntity detail = devJsonService.getOne(Condition.getQueryWrapper(devJson));
		return R.data(DevJsonWrapper.build().entityVO(detail));
	}
	/**
	 * 设备JSON 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入devJson")
	public R<IPage<DevJsonVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> devJson, Query query) {
		IPage<DevJsonEntity> pages = devJsonService.page(Condition.getPage(query), Condition.getQueryWrapper(devJson, DevJsonEntity.class));
		return R.data(DevJsonWrapper.build().pageVO(pages));
	}

	/**
	 * 设备JSON 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入devJson")
	public R<IPage<DevJsonVO>> page(DevJsonVO devJson, Query query) {
		IPage<DevJsonVO> pages = devJsonService.selectDevJsonPage(Condition.getPage(query), devJson);
		return R.data(pages);
	}

	/**
	 * 设备JSON 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入devJson")
	public R save(@Valid @RequestBody DevJsonEntity devJson) {
		return R.status(devJsonService.save(devJson));
	}

	/**
	 * 设备JSON 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入devJson")
	public R update(@Valid @RequestBody DevJsonEntity devJson) {
		return R.status(devJsonService.updateById(devJson));
	}

	/**
	 * 设备JSON 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入devJson")
	public R submit(@Valid @RequestBody DevJsonEntity devJson) {
		return R.status(devJsonService.saveOrUpdate(devJson));
	}

	/**
	 * 设备JSON 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(devJsonService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-devJson")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入devJson")
	public void exportDevJson(@Parameter(hidden = true) @RequestParam Map<String, Object> devJson, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<DevJsonEntity> queryWrapper = Condition.getQueryWrapper(devJson, DevJsonEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(DevJson::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(DevJsonEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<DevJsonExcel> list = devJsonService.exportDevJson(queryWrapper);
		ExcelUtil.export(response, "设备JSON数据" + DateUtil.time(), "设备JSON数据表", list, DevJsonExcel.class);
	}

}
