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
import com.liuchuan.iot.dev.pojo.entity.DevTopicEntity;
import com.liuchuan.iot.dev.pojo.vo.DevTopicVO;
import com.liuchuan.iot.dev.excel.DevTopicExcel;
import com.liuchuan.iot.dev.wrapper.DevTopicWrapper;
import com.liuchuan.iot.dev.service.IDevTopicService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 设备topic 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("dev/devTopic")
@Tag(name = "设备topic", description = "设备topic接口")
public class DevTopicController extends BladeController {

	private final IDevTopicService devTopicService;

	/**
	 * 设备topic 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devTopic")
	public R<DevTopicVO> detail(DevTopicEntity devTopic) {
		DevTopicEntity detail = devTopicService.getOne(Condition.getQueryWrapper(devTopic));
		return R.data(DevTopicWrapper.build().entityVO(detail));
	}
	/**
	 * 设备topic 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入devTopic")
	public R<IPage<DevTopicVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> devTopic, Query query) {
		IPage<DevTopicEntity> pages = devTopicService.page(Condition.getPage(query), Condition.getQueryWrapper(devTopic, DevTopicEntity.class));
		return R.data(DevTopicWrapper.build().pageVO(pages));
	}

	/**
	 * 设备topic 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入devTopic")
	public R<IPage<DevTopicVO>> page(DevTopicVO devTopic, Query query) {
		IPage<DevTopicVO> pages = devTopicService.selectDevTopicPage(Condition.getPage(query), devTopic);
		return R.data(pages);
	}

	/**
	 * 设备topic 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入devTopic")
	public R save(@Valid @RequestBody DevTopicEntity devTopic) {
		return R.status(devTopicService.save(devTopic));
	}

	/**
	 * 设备topic 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入devTopic")
	public R update(@Valid @RequestBody DevTopicEntity devTopic) {
		return R.status(devTopicService.updateById(devTopic));
	}

	/**
	 * 设备topic 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入devTopic")
	public R submit(@Valid @RequestBody DevTopicEntity devTopic) {
		return R.status(devTopicService.saveOrUpdate(devTopic));
	}

	/**
	 * 设备topic 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(devTopicService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-devTopic")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入devTopic")
	public void exportDevTopic(@Parameter(hidden = true) @RequestParam Map<String, Object> devTopic, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<DevTopicEntity> queryWrapper = Condition.getQueryWrapper(devTopic, DevTopicEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(DevTopic::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(DevTopicEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<DevTopicExcel> list = devTopicService.exportDevTopic(queryWrapper);
		ExcelUtil.export(response, "设备topic数据" + DateUtil.time(), "设备topic数据表", list, DevTopicExcel.class);
	}

}
