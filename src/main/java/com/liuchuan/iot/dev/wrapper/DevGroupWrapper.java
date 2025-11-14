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
package com.liuchuan.iot.dev.wrapper;

import org.springblade.common.cache.DictCache;
import org.springblade.common.enums.DictEnum;
import org.springblade.core.mp.support.BaseEntityWrapper;
import org.springblade.core.tool.node.ForestNodeMerger;
import org.springblade.core.tool.utils.BeanUtil;
import com.liuchuan.iot.dev.pojo.entity.DevGroupEntity;
import com.liuchuan.iot.dev.pojo.vo.DevGroupVO;
import org.springblade.modules.system.pojo.vo.DeptVO;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 设备分组 包装类,返回视图层所需的字段
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
public class DevGroupWrapper extends BaseEntityWrapper<DevGroupEntity, DevGroupVO>  {

	public static DevGroupWrapper build() {
		return new DevGroupWrapper();
 	}

	@Override
	public DevGroupVO entityVO(DevGroupEntity devGroup) {
		DevGroupVO devGroupVO = Objects.requireNonNull(BeanUtil.copyProperties(devGroup, DevGroupVO.class));

		//User createUser = UserCache.getUser(devGroup.getCreateUser());
		//User updateUser = UserCache.getUser(devGroup.getUpdateUser());
		//devGroupVO.setCreateUserName(createUser.getName());
		//devGroupVO.setUpdateUserName(updateUser.getName());

		return devGroupVO;
	}

	public List<DevGroupVO> listNodeLazyVO(List<DevGroupVO> list) {
		List<DevGroupVO> collect = list.stream().peek(dept -> {

		}).collect(Collectors.toList());
		return ForestNodeMerger.merge(collect);
	}

}
