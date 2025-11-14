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
package com.liuchuan.iot.workorder.controller;

import com.liuchuan.iot.workorder.pojo.entity.WorkorderLogEntity;
import com.liuchuan.iot.workorder.service.IWorkorderLogService;
import com.liuchuan.iot.workorder.service.IdService;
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
import org.springblade.core.secure.utils.AuthUtil;
import org.springblade.core.tool.api.R;
import org.springblade.core.tool.utils.BeanUtil;
import org.springblade.core.tool.utils.Func;
import org.springframework.web.bind.annotation.*;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.liuchuan.iot.workorder.pojo.entity.WorkorderListEntity;
import com.liuchuan.iot.workorder.pojo.vo.WorkorderListVO;
import com.liuchuan.iot.workorder.excel.WorkorderListExcel;
import com.liuchuan.iot.workorder.wrapper.WorkorderListWrapper;
import com.liuchuan.iot.workorder.service.IWorkorderListService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 工单信息 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("workorder/workorderList")
@Tag(name = "工单信息", description = "工单信息接口")
public class WorkorderListController extends BladeController {

	private final IWorkorderListService workorderListService;
	private final IWorkorderLogService workorderLogService;

	/**
	 * 工单信息 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入workorderList")
	public R<WorkorderListVO> detail(WorkorderListEntity workorderList) {
		WorkorderListEntity detail = workorderListService.getOne(Condition.getQueryWrapper(workorderList));
		return R.data(WorkorderListWrapper.build().entityVO(detail));
	}
	/**
	 * 工单信息 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入workorderList")
	public R<IPage<WorkorderListVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> workorderList, Query query) {
		IPage<WorkorderListEntity> pages = workorderListService.page(Condition.getPage(query), Condition.getQueryWrapper(workorderList, WorkorderListEntity.class));
		return R.data(WorkorderListWrapper.build().pageVO(pages));
	}
	@GetMapping("/listBack")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入workorderList")
	public R<IPage<WorkorderListVO>> listBack(@Parameter(hidden = true) @RequestParam Map<String, Object> workorderList, Query query) {
		QueryWrapper<WorkorderListEntity> queryWrapper = Condition.getQueryWrapper(workorderList, WorkorderListEntity.class);
		queryWrapper.ne("order_status", 0);
		IPage<WorkorderListEntity> pages = workorderListService.page(Condition.getPage(query),queryWrapper);
		return R.data(WorkorderListWrapper.build().pageVO(pages));
	}
	/**
	 * 工单信息 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入workorderList")
	public R<IPage<WorkorderListVO>> page(WorkorderListVO workorderList, Query query) {
		IPage<WorkorderListVO> pages = workorderListService.selectWorkorderListPage(Condition.getPage(query), workorderList);
		return R.data(pages);
	}

	/**
	 * 工单信息 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入workorderList")
	public R save(@Valid @RequestBody WorkorderListEntity workorderList) {
		return R.status(workorderListService.save(workorderList));
	}

	/**
	 * 工单信息 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入workorderList")
	public R update(@Valid @RequestBody WorkorderListEntity workorderList) {
		workorderList.setUpdateTime(LocalDateTime.now());
		boolean rs=workorderListService.updateById(workorderList);
		createLog(workorderList);
		return R.status(rs);
	}

	private void createLog(WorkorderListEntity workorderList){

		BladeUser user= AuthUtil.getUser();
		WorkorderListEntity order=workorderListService.getById(workorderList.getId());
		if(order==null){
			return;
		}
		WorkorderLogEntity log= BeanUtil.copyProperties(order, WorkorderLogEntity.class);
		IdService idService=new IdService();
		log.setId(idService.generateId());
		log.setCreateTime(LocalDateTime.now());
		log.setUpdateTime(LocalDateTime.now());
		log.setOrderId(order.getId());
		log.setOrderStatus(workorderList.getOrderStatus());
		log.setWxry(user.getNickName());

		workorderLogService.save(log);

	}


	/**
	 * 工单信息 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入workorderList")
	public R submit(@Valid @RequestBody WorkorderListEntity workorderList) {
		workorderList.setUpdateTime(LocalDateTime.now());
		createLog(workorderList);
		return R.status(workorderListService.saveOrUpdate(workorderList));
	}

	/**
	 * 工单信息 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(workorderListService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-workorderList")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入workorderList")
	public void exportWorkorderList(@Parameter(hidden = true) @RequestParam Map<String, Object> workorderList, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<WorkorderListEntity> queryWrapper = Condition.getQueryWrapper(workorderList, WorkorderListEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(WorkorderList::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(WorkorderListEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<WorkorderListExcel> list = workorderListService.exportWorkorderList(queryWrapper);
		ExcelUtil.export(response, "工单信息数据" + DateUtil.time(), "工单信息数据表", list, WorkorderListExcel.class);
	}

}
