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
package com.liuchuan.iot.data.controller;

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
import com.liuchuan.iot.data.pojo.entity.DevMessageEntity;
import com.liuchuan.iot.data.pojo.vo.DevMessageVO;
import com.liuchuan.iot.data.excel.DevMessageExcel;
import com.liuchuan.iot.data.wrapper.DevMessageWrapper;
import com.liuchuan.iot.data.service.IDevMessageService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 设备消息 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("data/devMessage")
@Tag(name = "设备消息", description = "设备消息接口")
public class DevMessageController extends BladeController {

	private final IDevMessageService devMessageService;

	/**
	 * 设备消息 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devMessage")
	public R<DevMessageVO> detail(DevMessageEntity devMessage) {
		DevMessageEntity detail = devMessageService.getOne(Condition.getQueryWrapper(devMessage));
		return R.data(DevMessageWrapper.build().entityVO(detail));
	}
	/**
	 * 设备消息 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入devMessage")
	public R<IPage<DevMessageVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> devMessage, Query query) {
		IPage<DevMessageEntity> pages = devMessageService.page(Condition.getPage(query), Condition.getQueryWrapper(devMessage, DevMessageEntity.class));
		return R.data(DevMessageWrapper.build().pageVO(pages));
	}

	/**
	 * 设备消息 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入devMessage")
	public R<IPage<DevMessageVO>> page(DevMessageVO devMessage, Query query) {
		IPage<DevMessageVO> pages = devMessageService.selectDevMessagePage(Condition.getPage(query), devMessage);
		return R.data(pages);
	}

	/**
	 * 设备消息 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入devMessage")
	public R save(@Valid @RequestBody DevMessageEntity devMessage) {
		return R.status(devMessageService.save(devMessage));
	}

	/**
	 * 设备消息 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入devMessage")
	public R update(@Valid @RequestBody DevMessageEntity devMessage) {
		return R.status(devMessageService.updateById(devMessage));
	}

	/**
	 * 设备消息 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入devMessage")
	public R submit(@Valid @RequestBody DevMessageEntity devMessage) {
		return R.status(devMessageService.saveOrUpdate(devMessage));
	}

	/**
	 * 设备消息 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(devMessageService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-devMessage")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入devMessage")
	public void exportDevMessage(@Parameter(hidden = true) @RequestParam Map<String, Object> devMessage, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<DevMessageEntity> queryWrapper = Condition.getQueryWrapper(devMessage, DevMessageEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(DevMessage::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(DevMessageEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<DevMessageExcel> list = devMessageService.exportDevMessage(queryWrapper);
		ExcelUtil.export(response, "设备消息数据" + DateUtil.time(), "设备消息数据表", list, DevMessageExcel.class);
	}

}
