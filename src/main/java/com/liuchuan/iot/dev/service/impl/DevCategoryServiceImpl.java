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

import com.liuchuan.iot.dev.pojo.entity.DevCategoryEntity;
import com.liuchuan.iot.dev.pojo.vo.DevCategoryVO;
import com.liuchuan.iot.dev.excel.DevCategoryExcel;
import com.liuchuan.iot.dev.mapper.DevCategoryMapper;
import com.liuchuan.iot.dev.service.IDevCategoryService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;

/**
 * 设备品类 服务实现类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Service
public class DevCategoryServiceImpl extends ServiceImpl<DevCategoryMapper, DevCategoryEntity> implements IDevCategoryService {

	@Override
	public IPage<DevCategoryVO> selectDevCategoryPage(IPage<DevCategoryVO> page, DevCategoryVO devCategory) {
		return page.setRecords(baseMapper.selectDevCategoryPage(page, devCategory));
	}


	@Override
	public List<DevCategoryExcel> exportDevCategory(Wrapper<DevCategoryEntity> queryWrapper) {
		List<DevCategoryExcel> devCategoryList = baseMapper.exportDevCategory(queryWrapper);
		//devCategoryList.forEach(devCategory -> {
		//	devCategory.setTypeName(DictCache.getValue(DictEnum.YES_NO, DevCategory.getType()));
		//});
		return devCategoryList;
	}

}
