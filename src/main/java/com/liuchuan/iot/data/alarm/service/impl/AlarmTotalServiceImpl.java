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
package com.liuchuan.iot.data.alarm.service.impl;

import com.liuchuan.iot.data.alarm.pojo.entity.AlarmTotalEntity;
import com.liuchuan.iot.data.alarm.pojo.vo.AlarmTotalVO;
import com.liuchuan.iot.data.alarm.excel.AlarmTotalExcel;
import com.liuchuan.iot.data.alarm.mapper.AlarmTotalMapper;
import com.liuchuan.iot.data.alarm.service.IAlarmTotalService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;

/**
 * 报警统计 服务实现类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Service
public class AlarmTotalServiceImpl extends ServiceImpl<AlarmTotalMapper, AlarmTotalEntity> implements IAlarmTotalService {

	@Override
	public IPage<AlarmTotalVO> selectAlarmTotalPage(IPage<AlarmTotalVO> page, AlarmTotalVO alarmTotal) {
		return page.setRecords(baseMapper.selectAlarmTotalPage(page, alarmTotal));
	}


	@Override
	public List<AlarmTotalExcel> exportAlarmTotal(Wrapper<AlarmTotalEntity> queryWrapper) {
		List<AlarmTotalExcel> alarmTotalList = baseMapper.exportAlarmTotal(queryWrapper);
		//alarmTotalList.forEach(alarmTotal -> {
		//	alarmTotal.setTypeName(DictCache.getValue(DictEnum.YES_NO, AlarmTotal.getType()));
		//});
		return alarmTotalList;
	}

}
