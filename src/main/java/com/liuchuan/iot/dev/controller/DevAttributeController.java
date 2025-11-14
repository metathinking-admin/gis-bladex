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
import com.liuchuan.iot.dev.pojo.entity.DevAttributeEntity;
import com.liuchuan.iot.dev.pojo.vo.DevAttributeVO;
import com.liuchuan.iot.dev.excel.DevAttributeExcel;
import com.liuchuan.iot.dev.wrapper.DevAttributeWrapper;
import com.liuchuan.iot.dev.service.IDevAttributeService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 功能属性 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("dev/devAttribute")
@Tag(name = "功能属性", description = "功能属性接口")
public class DevAttributeController extends BladeController {

	private final IDevAttributeService devAttributeService;

	/**
	 * 功能属性 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devAttribute")
	public R<DevAttributeVO> detail(DevAttributeEntity devAttribute) {
		DevAttributeEntity detail = devAttributeService.getOne(Condition.getQueryWrapper(devAttribute));
		return R.data(DevAttributeWrapper.build().entityVO(detail));
	}
	/**
	 * 功能属性 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入devAttribute")
	public R<IPage<DevAttributeVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> devAttribute, Query query) {
		IPage<DevAttributeEntity> pages = devAttributeService.page(Condition.getPage(query), Condition.getQueryWrapper(devAttribute, DevAttributeEntity.class));
		return R.data(DevAttributeWrapper.build().pageVO(pages));
	}

	/**
	 * 功能属性 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入devAttribute")
	public R<IPage<DevAttributeVO>> page(DevAttributeVO devAttribute, Query query) {
		IPage<DevAttributeVO> pages = devAttributeService.selectDevAttributePage(Condition.getPage(query), devAttribute);
		return R.data(pages);
	}

	/**
	 * 功能属性 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入devAttribute")
	public R save(@Valid @RequestBody DevAttributeEntity devAttribute) {
		return R.status(devAttributeService.save(devAttribute));
	}

	/**
	 * 功能属性 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入devAttribute")
	public R update(@Valid @RequestBody DevAttributeEntity devAttribute) {
		return R.status(devAttributeService.updateById(devAttribute));
	}

	/**
	 * 功能属性 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入devAttribute")
	public R submit(@Valid @RequestBody DevAttributeEntity devAttribute) {
		return R.status(devAttributeService.saveOrUpdate(devAttribute));
	}

	/**
	 * 功能属性 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(devAttributeService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-devAttribute")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入devAttribute")
	public void exportDevAttribute(@Parameter(hidden = true) @RequestParam Map<String, Object> devAttribute, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<DevAttributeEntity> queryWrapper = Condition.getQueryWrapper(devAttribute, DevAttributeEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(DevAttribute::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(DevAttributeEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<DevAttributeExcel> list = devAttributeService.exportDevAttribute(queryWrapper);
		ExcelUtil.export(response, "功能属性数据" + DateUtil.time(), "功能属性数据表", list, DevAttributeExcel.class);
	}

}
