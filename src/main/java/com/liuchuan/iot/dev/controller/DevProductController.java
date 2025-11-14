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

import com.liuchuan.iot.dev.pojo.entity.DevCsEntity;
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
import com.liuchuan.iot.dev.pojo.entity.DevProductEntity;
import com.liuchuan.iot.dev.pojo.vo.DevProductVO;
import com.liuchuan.iot.dev.excel.DevProductExcel;
import com.liuchuan.iot.dev.wrapper.DevProductWrapper;
import com.liuchuan.iot.dev.service.IDevProductService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 产品信息 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("dev/devProduct")
@Tag(name = "产品信息", description = "产品信息接口")
public class DevProductController extends BladeController {

	private final IDevProductService devProductService;

	@GetMapping("/listAll")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "", description  = "")
	public R<List<DevProductEntity>> listAll() {
		List<DevProductEntity> list=devProductService.list(new QueryWrapper<>());
		return R.data(list);
	}
	/**
	 * 产品信息 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devProduct")
	public R<DevProductVO> detail(DevProductEntity devProduct) {
		DevProductEntity detail = devProductService.getOne(Condition.getQueryWrapper(devProduct));
		return R.data(DevProductWrapper.build().entityVO(detail));
	}
	/**
	 * 产品信息 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入devProduct")
	public R<IPage<DevProductVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> devProduct, Query query) {
		IPage<DevProductEntity> pages = devProductService.page(Condition.getPage(query), Condition.getQueryWrapper(devProduct, DevProductEntity.class));
		return R.data(DevProductWrapper.build().pageVO(pages));
	}

	/**
	 * 产品信息 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入devProduct")
	public R<IPage<DevProductVO>> page(DevProductVO devProduct, Query query) {
		IPage<DevProductVO> pages = devProductService.selectDevProductPage(Condition.getPage(query), devProduct);
		return R.data(pages);
	}

	/**
	 * 产品信息 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入devProduct")
	public R save(@Valid @RequestBody DevProductEntity devProduct) {
		return R.status(devProductService.save(devProduct));
	}

	/**
	 * 产品信息 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入devProduct")
	public R update(@Valid @RequestBody DevProductEntity devProduct) {
		return R.status(devProductService.updateById(devProduct));
	}

	/**
	 * 产品信息 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入devProduct")
	public R submit(@Valid @RequestBody DevProductEntity devProduct) {
		return R.status(devProductService.saveOrUpdate(devProduct));
	}

	/**
	 * 产品信息 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(devProductService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-devProduct")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入devProduct")
	public void exportDevProduct(@Parameter(hidden = true) @RequestParam Map<String, Object> devProduct, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<DevProductEntity> queryWrapper = Condition.getQueryWrapper(devProduct, DevProductEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(DevProduct::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(DevProductEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<DevProductExcel> list = devProductService.exportDevProduct(queryWrapper);
		ExcelUtil.export(response, "产品信息数据" + DateUtil.time(), "产品信息数据表", list, DevProductExcel.class);
	}

}
