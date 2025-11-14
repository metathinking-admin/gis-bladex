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
import com.liuchuan.iot.data.pojo.entity.DevTagdataEntity;
import com.liuchuan.iot.data.pojo.vo.DevTagdataVO;
import com.liuchuan.iot.data.excel.DevTagdataExcel;
import com.liuchuan.iot.data.wrapper.DevTagdataWrapper;
import com.liuchuan.iot.data.service.IDevTagdataService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 数据记录 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("data/devTagdata")
@Tag(name = "数据记录", description = "数据记录接口")
public class DevTagdataController extends BladeController {

	private final IDevTagdataService devTagdataService;

	@GetMapping("/filterByID")
	@ApiOperationSupport(order = 1)
	public List<DevTagdataEntity> filterByID(Long deviceid,String tagcode) {
		Map rs=new HashMap();
		Date mindt =cn.hutool.core.date.DateUtil.offsetDay(new Date(),-30);
		QueryWrapper<DevTagdataEntity> queryWrapper=new QueryWrapper<>();
		queryWrapper.eq("dev_id",deviceid);
		queryWrapper.eq("tag_code",tagcode);
		//queryWrapper.ge("record_time",mindt);
		queryWrapper.orderByDesc("record_time");
		queryWrapper.last("limit 100");
		List<DevTagdataEntity> css = devTagdataService.list(queryWrapper);
		return css;
	}
	/**
	 * 数据记录 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devTagdata")
	public R<DevTagdataVO> detail(DevTagdataEntity devTagdata) {
		DevTagdataEntity detail = devTagdataService.getOne(Condition.getQueryWrapper(devTagdata));
		return R.data(DevTagdataWrapper.build().entityVO(detail));
	}
	/**
	 * 数据记录 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入devTagdata")
	public R<IPage<DevTagdataVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> devTagdata, Query query) {
		IPage<DevTagdataEntity> pages = devTagdataService.page(Condition.getPage(query), Condition.getQueryWrapper(devTagdata, DevTagdataEntity.class));
		return R.data(DevTagdataWrapper.build().pageVO(pages));
	}

	/**
	 * 数据记录 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入devTagdata")
	public R<IPage<DevTagdataVO>> page(DevTagdataVO devTagdata, Query query) {
		IPage<DevTagdataVO> pages = devTagdataService.selectDevTagdataPage(Condition.getPage(query), devTagdata);
		return R.data(pages);
	}

	/**
	 * 数据记录 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入devTagdata")
	public R save(@Valid @RequestBody DevTagdataEntity devTagdata) {
		return R.status(devTagdataService.save(devTagdata));
	}

	/**
	 * 数据记录 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入devTagdata")
	public R update(@Valid @RequestBody DevTagdataEntity devTagdata) {
		return R.status(devTagdataService.updateById(devTagdata));
	}

	/**
	 * 数据记录 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入devTagdata")
	public R submit(@Valid @RequestBody DevTagdataEntity devTagdata) {
		return R.status(devTagdataService.saveOrUpdate(devTagdata));
	}

	/**
	 * 数据记录 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(devTagdataService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-devTagdata")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入devTagdata")
	public void exportDevTagdata(@Parameter(hidden = true) @RequestParam Map<String, Object> devTagdata, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<DevTagdataEntity> queryWrapper = Condition.getQueryWrapper(devTagdata, DevTagdataEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(DevTagdata::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(DevTagdataEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<DevTagdataExcel> list = devTagdataService.exportDevTagdata(queryWrapper);
		ExcelUtil.export(response, "数据记录数据" + DateUtil.time(), "数据记录数据表", list, DevTagdataExcel.class);
	}

}
