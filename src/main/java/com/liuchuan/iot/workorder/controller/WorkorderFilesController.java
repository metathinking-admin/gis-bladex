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

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.liuchuan.iot.workorder.excel.WorkorderLogExcel;
import com.liuchuan.iot.workorder.pojo.entity.WorkorderFiles;
import com.liuchuan.iot.workorder.pojo.entity.WorkorderLogEntity;
import com.liuchuan.iot.workorder.pojo.vo.WorkorderLogVO;
import com.liuchuan.iot.workorder.service.IWorkorderFilesService;
import com.liuchuan.iot.workorder.service.IWorkorderLogService;
import com.liuchuan.iot.workorder.wrapper.WorkorderLogWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.mp.support.Condition;
import org.springblade.core.mp.support.Query;
import org.springblade.core.secure.BladeUser;
import org.springblade.core.secure.annotation.PreAuth;
import org.springblade.core.tool.api.R;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.tool.utils.Func;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 工单日志 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("workorder/files")
@Tag(name = "工单日志", description = "工单日志接口")
public class WorkorderFilesController extends BladeController {

	private final IWorkorderFilesService workorderFilesService;

	@GetMapping("/listByOrderId")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R<List<WorkorderFiles>> listByOrderId(String id) {
		QueryWrapper<WorkorderFiles> queryWrapper = new QueryWrapper<>();
		queryWrapper.eq("order_id", id);
		List<WorkorderFiles> list = workorderFilesService.list(queryWrapper);
		return R.data(list);
	}

	/**
	 * 工单日志 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(workorderFilesService.removeByIds(Func.toLongList(ids)));
	}




}
