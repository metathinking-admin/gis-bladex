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
package com.liuchuan.iot.workorder.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.liuchuan.iot.workorder.pojo.entity.WorkorderListEntity;
import com.liuchuan.iot.workorder.pojo.vo.WorkorderListVO;
import com.liuchuan.iot.workorder.excel.WorkorderListExcel;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 工单信息 服务类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
public interface IWorkorderListService extends IService<WorkorderListEntity> {
	/**
	 * 自定义分页
	 *
	 * @param page
	 * @param workorderList
	 * @return
	 */
	IPage<WorkorderListVO> selectWorkorderListPage(IPage<WorkorderListVO> page, WorkorderListVO workorderList);


	/**
	 * 导出数据
	 *
	 * @param queryWrapper
	 * @return
	 */
	List<WorkorderListExcel> exportWorkorderList(Wrapper<WorkorderListEntity> queryWrapper);

}
