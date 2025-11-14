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
package com.liuchuan.iot.dev.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.liuchuan.iot.dev.pojo.entity.DevGroupEntity;
import com.liuchuan.iot.dev.pojo.vo.DevGroupVO;
import com.liuchuan.iot.dev.excel.DevGroupExcel;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springblade.modules.system.pojo.entity.Dept;
import org.springblade.modules.system.pojo.vo.DeptVO;

import java.util.List;
import java.util.Map;

/**
 * 设备分组 服务类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
public interface IDevGroupService extends IService<DevGroupEntity> {
	/**
	 * 自定义分页
	 *
	 * @param page
	 * @param devGroup
	 * @return
	 */
	IPage<DevGroupVO> selectDevGroupPage(IPage<DevGroupVO> page, DevGroupVO devGroup);


	/**
	 * 导出数据
	 *
	 * @param queryWrapper
	 * @return
	 */
	List<DevGroupExcel> exportDevGroup(Wrapper<DevGroupEntity> queryWrapper);

	List<DevGroupVO> tree(Long parentID);

	List<DevGroupVO> lazyTree(String tenantId, Long parentId);

	List<DevGroupVO> lazyList(String tenantId, Long parentId, Map<String, Object> param);
	boolean submit(DevGroupEntity devGroup);

}
