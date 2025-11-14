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

import com.liuchuan.iot.dev.pojo.entity.DevBaseinfoEntity;
import com.liuchuan.iot.dev.pojo.vo.DevBaseinfoVO;
import com.liuchuan.iot.dev.excel.DevBaseinfoExcel;
import com.liuchuan.iot.dev.mapper.DevBaseinfoMapper;
import com.liuchuan.iot.dev.service.IDevBaseinfoService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;

/**
 * 设备列表 服务实现类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Service
public class DevBaseinfoServiceImpl extends ServiceImpl<DevBaseinfoMapper, DevBaseinfoEntity> implements IDevBaseinfoService {

	@Override
	public IPage<DevBaseinfoVO> selectDevBaseinfoPage(IPage<DevBaseinfoVO> page, DevBaseinfoVO devBaseinfo) {
		return page.setRecords(baseMapper.selectDevBaseinfoPage(page, devBaseinfo));
	}


	@Override
	public List<DevBaseinfoExcel> exportDevBaseinfo(Wrapper<DevBaseinfoEntity> queryWrapper) {
		List<DevBaseinfoExcel> devBaseinfoList = baseMapper.exportDevBaseinfo(queryWrapper);
		//devBaseinfoList.forEach(devBaseinfo -> {
		//	devBaseinfo.setTypeName(DictCache.getValue(DictEnum.YES_NO, DevBaseinfo.getType()));
		//});
		return devBaseinfoList;
	}

}
