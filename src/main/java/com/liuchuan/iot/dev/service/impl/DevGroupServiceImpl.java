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
package com.liuchuan.iot.dev.service.impl;

import com.liuchuan.iot.dev.pojo.entity.DevGroupEntity;
import com.liuchuan.iot.dev.pojo.vo.DevGroupVO;
import com.liuchuan.iot.dev.excel.DevGroupExcel;
import com.liuchuan.iot.dev.mapper.DevGroupMapper;
import com.liuchuan.iot.dev.service.IDevGroupService;
import org.springblade.common.cache.SysCache;
import org.springblade.core.log.exception.ServiceException;
import org.springblade.core.secure.utils.AuthUtil;
import org.springblade.core.tool.constant.BladeConstant;
import org.springblade.core.tool.node.ForestNodeMerger;
import org.springblade.core.tool.utils.Func;
import org.springblade.core.tool.utils.StringPool;
import org.springblade.modules.system.pojo.entity.Dept;
import org.springblade.modules.system.pojo.vo.DeptVO;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;
import java.util.Map;

/**
 * 设备分组 服务实现类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Service
public class DevGroupServiceImpl extends ServiceImpl<DevGroupMapper, DevGroupEntity> implements IDevGroupService {
	private static final String TENANT_ID = "tenantId";
	private static final String PARENT_ID = "parentId";

	@Override
	public IPage<DevGroupVO> selectDevGroupPage(IPage<DevGroupVO> page, DevGroupVO devGroup) {
		return page.setRecords(baseMapper.selectDevGroupPage(page, devGroup));
	}


	@Override
	public List<DevGroupExcel> exportDevGroup(Wrapper<DevGroupEntity> queryWrapper) {
		List<DevGroupExcel> devGroupList = baseMapper.exportDevGroup(queryWrapper);
		//devGroupList.forEach(devGroup -> {
		//	devGroup.setTypeName(DictCache.getValue(DictEnum.YES_NO, DevGroup.getType()));
		//});
		return devGroupList;
	}

	@Override
	public List<DevGroupVO> tree(Long parentID) {

		return ForestNodeMerger.merge(baseMapper.tree(parentID));
	}

	@Override
	public List<DevGroupVO> lazyTree(String tenantId, Long parentId) {

		return ForestNodeMerger.merge(baseMapper.lazyTree(tenantId, parentId));
	}

	@Override
	public List<DevGroupVO> lazyList(String tenantId, Long parentId, Map<String, Object> param) {
		// 设置租户ID
		if (AuthUtil.isAdministrator()) {
			tenantId = StringPool.EMPTY;
		}
		String paramTenantId = Func.toStr(param.get(TENANT_ID));
		if (Func.isNotEmpty(paramTenantId) ) {
			tenantId = paramTenantId;
		}
		// 判断点击搜索但是没有查询条件的情况
		if (Func.isEmpty(param.get(PARENT_ID)) && param.size() == 1) {
			parentId = -1L;
		}

		return baseMapper.lazyList(tenantId, parentId, param);
	}

	@Override
	public boolean submit(DevGroupEntity devGroup) {
		if (Func.isEmpty(devGroup.getParentId())) {
			devGroup.setTenantId(AuthUtil.getTenantId());
			devGroup.setParentId(-1L);

		}
		if (devGroup.getParentId() > 0) {
			DevGroupEntity parent = getById(devGroup.getParentId());
			if (Func.toLong(devGroup.getParentId()) == Func.toLong(devGroup.getId())) {
				throw new ServiceException("父节点不可选择自身!");
			}
			devGroup.setTenantId(parent.getTenantId());

		}
		devGroup.setIsDeleted(BladeConstant.DB_NOT_DELETED);
		return saveOrUpdate(devGroup);
	}

}
