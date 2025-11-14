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
package com.liuchuan.iot.patrol.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.liuchuan.iot.patrol.pojo.entity.PatrolExecuteEntity;
import com.liuchuan.iot.patrol.pojo.vo.PatrolExecuteVO;
import com.liuchuan.iot.patrol.excel.PatrolExecuteExcel;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 巡检执行记录 服务类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
public interface IPatrolExecuteService extends IService<PatrolExecuteEntity> {
	/**
	 * 自定义分页
	 *
	 * @param page
	 * @param patrolExecute
	 * @return
	 */
	IPage<PatrolExecuteVO> selectPatrolExecutePage(IPage<PatrolExecuteVO> page, PatrolExecuteVO patrolExecute);


	/**
	 * 导出数据
	 *
	 * @param queryWrapper
	 * @return
	 */
	List<PatrolExecuteExcel> exportPatrolExecute(Wrapper<PatrolExecuteEntity> queryWrapper);

}
