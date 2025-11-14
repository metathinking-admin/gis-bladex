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
package com.liuchuan.iot.workorder.service.impl;

import com.liuchuan.iot.workorder.pojo.entity.WorkorderFormEntity;
import com.liuchuan.iot.workorder.pojo.vo.WorkorderFormVO;
import com.liuchuan.iot.workorder.excel.WorkorderFormExcel;
import com.liuchuan.iot.workorder.mapper.WorkorderFormMapper;
import com.liuchuan.iot.workorder.service.IWorkorderFormService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;

/**
 * 工单回填表单 服务实现类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Service
public class WorkorderFormServiceImpl extends ServiceImpl<WorkorderFormMapper, WorkorderFormEntity> implements IWorkorderFormService {

	@Override
	public IPage<WorkorderFormVO> selectWorkorderFormPage(IPage<WorkorderFormVO> page, WorkorderFormVO workorderForm) {
		return page.setRecords(baseMapper.selectWorkorderFormPage(page, workorderForm));
	}


	@Override
	public List<WorkorderFormExcel> exportWorkorderForm(Wrapper<WorkorderFormEntity> queryWrapper) {
		List<WorkorderFormExcel> workorderFormList = baseMapper.exportWorkorderForm(queryWrapper);
		//workorderFormList.forEach(workorderForm -> {
		//	workorderForm.setTypeName(DictCache.getValue(DictEnum.YES_NO, WorkorderForm.getType()));
		//});
		return workorderFormList;
	}

}
