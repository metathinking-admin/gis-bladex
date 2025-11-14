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

import com.liuchuan.iot.dev.pojo.entity.DevFaultEntity;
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
import com.liuchuan.iot.dev.pojo.entity.DevBaseinfoEntity;
import com.liuchuan.iot.dev.pojo.vo.DevBaseinfoVO;
import com.liuchuan.iot.dev.excel.DevBaseinfoExcel;
import com.liuchuan.iot.dev.wrapper.DevBaseinfoWrapper;
import com.liuchuan.iot.dev.service.IDevBaseinfoService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 设备列表 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("dev/devBaseinfo")
@Tag(name = "设备列表", description = "设备列表接口")
public class DevBaseinfoController extends BladeController {

	private final IDevBaseinfoService devBaseinfoService;

	@GetMapping("/total")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devFault")
	public R<List<Map<String,Object>> > total(@Parameter(hidden = true) @RequestParam Map<String, Object> devBaseinfo, Query query) {
		QueryWrapper<DevBaseinfoEntity> queryWrapper = new QueryWrapper<>();
		queryWrapper.select("count(*) as total,cs_id as csId,product_id as productId,device_status as deviceStatus,work_status as workStatus");
		queryWrapper.groupBy("cs_id,product_id,device_status,work_status");
		if(null!=devBaseinfo&&null!=devBaseinfo.get("csId")){
			queryWrapper.eq("cs_id",devBaseinfo.get("csId"));
		}
		if(null!=devBaseinfo&&null!=devBaseinfo.get("productId")){
			queryWrapper.eq("product_id",devBaseinfo.get("productId"));
		}
		if(null!=devBaseinfo&&null!=devBaseinfo.get("deviceStatus")){
			queryWrapper.eq("device_status",devBaseinfo.get("deviceStatus"));
		}
		if(null!=devBaseinfo&&null!=devBaseinfo.get("workStatus")){
			queryWrapper.eq("work_status",devBaseinfo.get("workStatus"));
		}

		List<Map<String,Object>> rs=devBaseinfoService.listMaps(queryWrapper);

		return R.data(rs);
	}
	@PostMapping("/updateStatus")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R updateStatus(@Parameter(name = "主键集合", required = true) @RequestParam String ids,@RequestParam String status) {
		QueryWrapper<DevBaseinfoEntity> queryWrapper=new QueryWrapper<>();
		queryWrapper.in("dev_id", Func.toLongList(ids));
		DevBaseinfoEntity db=new DevBaseinfoEntity();
		db.setWorkStatus(status);
		boolean flag = devBaseinfoService.update(db,queryWrapper);
		return R.status(flag);
	}
	/**
	 * 设备列表 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devBaseinfo")
	public R<DevBaseinfoVO> detail(DevBaseinfoEntity devBaseinfo) {
		DevBaseinfoEntity detail = devBaseinfoService.getOne(Condition.getQueryWrapper(devBaseinfo));
		return R.data(DevBaseinfoWrapper.build().entityVO(detail));
	}
	/**
	 * 设备列表 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入devBaseinfo")
	public R<IPage<DevBaseinfoVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> devBaseinfo, Query query) {
		IPage<DevBaseinfoEntity> pages = devBaseinfoService.page(Condition.getPage(query), Condition.getQueryWrapper(devBaseinfo, DevBaseinfoEntity.class));
		return R.data(DevBaseinfoWrapper.build().pageVO(pages));
	}

	/**
	 * 设备列表 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入devBaseinfo")
	public R<IPage<DevBaseinfoVO>> page(DevBaseinfoVO devBaseinfo, Query query) {
		IPage<DevBaseinfoVO> pages = devBaseinfoService.selectDevBaseinfoPage(Condition.getPage(query), devBaseinfo);
		return R.data(pages);
	}

	/**
	 * 设备列表 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入devBaseinfo")
	public R save(@Valid @RequestBody DevBaseinfoEntity devBaseinfo) {
		return R.status(devBaseinfoService.save(devBaseinfo));
	}

	/**
	 * 设备列表 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入devBaseinfo")
	public R update(@Valid @RequestBody DevBaseinfoEntity devBaseinfo) {
		return R.status(devBaseinfoService.updateById(devBaseinfo));
	}

	/**
	 * 设备列表 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入devBaseinfo")
	public R submit(@Valid @RequestBody DevBaseinfoEntity devBaseinfo) {
		return R.status(devBaseinfoService.saveOrUpdate(devBaseinfo));
	}

	/**
	 * 设备列表 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(devBaseinfoService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-devBaseinfo")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入devBaseinfo")
	public void exportDevBaseinfo(@Parameter(hidden = true) @RequestParam Map<String, Object> devBaseinfo, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<DevBaseinfoEntity> queryWrapper = Condition.getQueryWrapper(devBaseinfo, DevBaseinfoEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(DevBaseinfo::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(DevBaseinfoEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<DevBaseinfoExcel> list = devBaseinfoService.exportDevBaseinfo(queryWrapper);
		ExcelUtil.export(response, "设备列表数据" + DateUtil.time(), "设备列表数据表", list, DevBaseinfoExcel.class);
	}

}
