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
package com.liuchuan.iot.patrol.service.impl;

import com.liuchuan.iot.patrol.pojo.entity.PatrolPlanEntity;
import com.liuchuan.iot.patrol.pojo.vo.PatrolPlanVO;
import com.liuchuan.iot.patrol.excel.PatrolPlanExcel;
import com.liuchuan.iot.patrol.mapper.PatrolPlanMapper;
import com.liuchuan.iot.patrol.service.IPatrolPlanService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;

/**
 * 巡检计划 服务实现类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Service
public class PatrolPlanServiceImpl extends ServiceImpl<PatrolPlanMapper, PatrolPlanEntity> implements IPatrolPlanService {

	@Override
	public IPage<PatrolPlanVO> selectPatrolPlanPage(IPage<PatrolPlanVO> page, PatrolPlanVO patrolPlan) {
		return page.setRecords(baseMapper.selectPatrolPlanPage(page, patrolPlan));
	}


	@Override
	public List<PatrolPlanExcel> exportPatrolPlan(Wrapper<PatrolPlanEntity> queryWrapper) {
		List<PatrolPlanExcel> patrolPlanList = baseMapper.exportPatrolPlan(queryWrapper);
		//patrolPlanList.forEach(patrolPlan -> {
		//	patrolPlan.setTypeName(DictCache.getValue(DictEnum.YES_NO, PatrolPlan.getType()));
		//});
		return patrolPlanList;
	}

}
