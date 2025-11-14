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
import com.liuchuan.iot.dev.pojo.entity.DevLinkEntity;
import com.liuchuan.iot.dev.pojo.vo.DevLinkVO;
import com.liuchuan.iot.dev.excel.DevLinkExcel;
import com.liuchuan.iot.dev.wrapper.DevLinkWrapper;
import com.liuchuan.iot.dev.service.IDevLinkService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 设备连接 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("dev/devLink")
@Tag(name = "设备连接", description = "设备连接接口")
public class DevLinkController extends BladeController {

	private final IDevLinkService devLinkService;

	/**
	 * 设备连接 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devLink")
	public R<DevLinkVO> detail(DevLinkEntity devLink) {
		DevLinkEntity detail = devLinkService.getOne(Condition.getQueryWrapper(devLink));
		return R.data(DevLinkWrapper.build().entityVO(detail));
	}
	/**
	 * 设备连接 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入devLink")
	public R<IPage<DevLinkVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> devLink, Query query) {
		IPage<DevLinkEntity> pages = devLinkService.page(Condition.getPage(query), Condition.getQueryWrapper(devLink, DevLinkEntity.class));
		return R.data(DevLinkWrapper.build().pageVO(pages));
	}

	/**
	 * 设备连接 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入devLink")
	public R<IPage<DevLinkVO>> page(DevLinkVO devLink, Query query) {
		IPage<DevLinkVO> pages = devLinkService.selectDevLinkPage(Condition.getPage(query), devLink);
		return R.data(pages);
	}

	/**
	 * 设备连接 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入devLink")
	public R save(@Valid @RequestBody DevLinkEntity devLink) {
		return R.status(devLinkService.save(devLink));
	}

	/**
	 * 设备连接 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入devLink")
	public R update(@Valid @RequestBody DevLinkEntity devLink) {
		return R.status(devLinkService.updateById(devLink));
	}

	/**
	 * 设备连接 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入devLink")
	public R submit(@Valid @RequestBody DevLinkEntity devLink) {
		return R.status(devLinkService.saveOrUpdate(devLink));
	}

	/**
	 * 设备连接 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(devLinkService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-devLink")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入devLink")
	public void exportDevLink(@Parameter(hidden = true) @RequestParam Map<String, Object> devLink, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<DevLinkEntity> queryWrapper = Condition.getQueryWrapper(devLink, DevLinkEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(DevLink::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(DevLinkEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<DevLinkExcel> list = devLinkService.exportDevLink(queryWrapper);
		ExcelUtil.export(response, "设备连接数据" + DateUtil.time(), "设备连接数据表", list, DevLinkExcel.class);
	}

}
