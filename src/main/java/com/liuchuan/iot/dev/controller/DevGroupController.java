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

import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import lombok.AllArgsConstructor;
import jakarta.validation.Valid;

import org.springblade.common.cache.DictCache;
import org.springblade.common.enums.DictEnum;
import org.springblade.core.cache.utils.CacheUtil;
import org.springblade.core.secure.BladeUser;
import org.springblade.core.secure.annotation.PreAuth;
import org.springblade.core.mp.support.Condition;
import org.springblade.core.mp.support.Query;
import org.springblade.core.secure.utils.AuthUtil;
import org.springblade.core.tool.api.R;
import org.springblade.core.tool.support.Kv;
import org.springblade.core.tool.utils.Func;
import org.springblade.modules.system.pojo.vo.DeptVO;
import org.springblade.modules.system.wrapper.DeptWrapper;
import org.springframework.web.bind.annotation.*;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.liuchuan.iot.dev.pojo.entity.DevGroupEntity;
import com.liuchuan.iot.dev.pojo.vo.DevGroupVO;
import com.liuchuan.iot.dev.excel.DevGroupExcel;
import com.liuchuan.iot.dev.wrapper.DevGroupWrapper;
import com.liuchuan.iot.dev.service.IDevGroupService;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.tool.utils.DateUtil;
import org.springblade.core.excel.util.ExcelUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.constant.RoleConstant;
import java.util.Map;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

import static org.springblade.core.cache.constant.CacheConstant.SYS_CACHE;

/**
 * 设备分组 控制器
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@RestController
@AllArgsConstructor
@RequestMapping("dev/devGroup")
@Tag(name = "设备分组", description = "设备分组接口")
public class DevGroupController extends BladeController {

	private final IDevGroupService devGroupService;
	@GetMapping("/lazy-list")
	@Parameters({
		@Parameter(name = "deptName", description = "部门名称", in = ParameterIn.QUERY, schema = @Schema(type = "string")),
		@Parameter(name = "fullName", description = "部门全称", in = ParameterIn.QUERY, schema = @Schema(type = "string"))
	})
	@ApiOperationSupport(order = 3)
	@Operation(summary = "懒加载列表", description = "传入devgroup")
	public R<List<DevGroupVO>> lazyList(@Parameter(hidden = true) @RequestParam Map<String, Object> devgroup, Long parentId, BladeUser bladeUser) {
		List<DevGroupVO> list = devGroupService.lazyList(bladeUser.getTenantId(), parentId, devgroup);
		return R.data(DevGroupWrapper.build().listNodeLazyVO(list));
	}



	@GetMapping("/lazy-tree")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "懒加载树形结构", description = "树形结构")
	public R<List<DevGroupVO>> lazyTree(String tenantId, Long parentId, BladeUser bladeUser) {
		List<DevGroupVO> tree = devGroupService.lazyTree(Func.toStrWithEmpty(tenantId, bladeUser.getTenantId()), parentId);
		return R.data(tree);
	}

	@GetMapping("/tree")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "树形结构", description = "树形结构")
	public R<List<DevGroupVO>> tree(DevGroupEntity devGroup) {
		List<DevGroupVO> trees = devGroupService.tree(-1L);
		return R.data(trees);
	}
	/**
	 * 设备分组 详情
	 */
	@GetMapping("/detail")
	@ApiOperationSupport(order = 1)
	@Operation(summary = "详情", description  = "传入devGroup")
	public R<DevGroupVO> detail(DevGroupEntity devGroup) {
		DevGroupEntity detail = devGroupService.getOne(Condition.getQueryWrapper(devGroup));
		return R.data(DevGroupWrapper.build().entityVO(detail));
	}
	/**
	 * 设备分组 分页
	 */
	@GetMapping("/list")
	@ApiOperationSupport(order = 2)
	@Operation(summary = "分页", description  = "传入devGroup")
	public R<IPage<DevGroupVO>> list(@Parameter(hidden = true) @RequestParam Map<String, Object> devGroup, Query query) {
		IPage<DevGroupEntity> pages = devGroupService.page(Condition.getPage(query), Condition.getQueryWrapper(devGroup, DevGroupEntity.class));
		return R.data(DevGroupWrapper.build().pageVO(pages));
	}

	/**
	 * 设备分组 自定义分页
	 */
	@GetMapping("/page")
	@ApiOperationSupport(order = 3)
	@Operation(summary = "分页", description  = "传入devGroup")
	public R<IPage<DevGroupVO>> page(DevGroupVO devGroup, Query query) {
		IPage<DevGroupVO> pages = devGroupService.selectDevGroupPage(Condition.getPage(query), devGroup);
		return R.data(pages);
	}

	/**
	 * 设备分组 新增
	 */
	@PostMapping("/save")
	@ApiOperationSupport(order = 4)
	@Operation(summary = "新增", description  = "传入devGroup")
	public R save(@Valid @RequestBody DevGroupEntity devGroup) {
		return R.status(devGroupService.save(devGroup));
	}

	/**
	 * 设备分组 修改
	 */
	@PostMapping("/update")
	@ApiOperationSupport(order = 5)
	@Operation(summary = "修改", description  = "传入devGroup")
	public R update(@Valid @RequestBody DevGroupEntity devGroup) {
		return R.status(devGroupService.updateById(devGroup));
	}

	/**
	 * 设备分组 新增或修改
	 */
	@PostMapping("/submit")
	@ApiOperationSupport(order = 6)
	@Operation(summary = "新增或修改", description  = "传入devGroup")
	public R submit(@Valid @RequestBody DevGroupEntity devGroup) {

		if (devGroupService.submit(devGroup)) {

			// 返回懒加载树更新节点所需字段
			Kv kv = Kv.create().set("id", String.valueOf(devGroup.getId())).set("tenantId", devGroup.getTenantId())
				.set("groupName", devGroup.getGroupName()).set("groupCode", devGroup.getGroupCode())
				.set("parentId", devGroup.getParentId());
			return R.data(kv);
		}
		return R.fail("操作失败");
	}

	/**
	 * 设备分组 删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除", description  = "传入ids")
	public R remove(@Parameter(name = "主键集合", required = true) @RequestParam String ids) {
		return R.status(devGroupService.removeByIds(Func.toLongList(ids)));
	}


	/**
	 * 导出数据
	 */
	@PreAuth(RoleConstant.HAS_ROLE_ADMIN)
	@GetMapping("/export-devGroup")
	@ApiOperationSupport(order = 9)
	@Operation(summary = "导出数据", description  = "传入devGroup")
	public void exportDevGroup(@Parameter(hidden = true) @RequestParam Map<String, Object> devGroup, BladeUser bladeUser, HttpServletResponse response) {
		QueryWrapper<DevGroupEntity> queryWrapper = Condition.getQueryWrapper(devGroup, DevGroupEntity.class);
		//if (!AuthUtil.isAdministrator()) {
		//	queryWrapper.lambda().eq(DevGroup::getTenantId, bladeUser.getTenantId());
		//}
		queryWrapper.lambda().eq(DevGroupEntity::getIsDeleted, BladeConstant.DB_NOT_DELETED);
		List<DevGroupExcel> list = devGroupService.exportDevGroup(queryWrapper);
		ExcelUtil.export(response, "设备分组数据" + DateUtil.time(), "设备分组数据表", list, DevGroupExcel.class);
	}

}
