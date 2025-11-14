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

import com.liuchuan.iot.dev.pojo.entity.DevTopicEntity;
import com.liuchuan.iot.dev.pojo.vo.DevTopicVO;
import com.liuchuan.iot.dev.excel.DevTopicExcel;
import com.liuchuan.iot.dev.mapper.DevTopicMapper;
import com.liuchuan.iot.dev.service.IDevTopicService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;

/**
 * 设备topic 服务实现类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Service
public class DevTopicServiceImpl extends ServiceImpl<DevTopicMapper, DevTopicEntity> implements IDevTopicService {

	@Override
	public IPage<DevTopicVO> selectDevTopicPage(IPage<DevTopicVO> page, DevTopicVO devTopic) {
		return page.setRecords(baseMapper.selectDevTopicPage(page, devTopic));
	}


	@Override
	public List<DevTopicExcel> exportDevTopic(Wrapper<DevTopicEntity> queryWrapper) {
		List<DevTopicExcel> devTopicList = baseMapper.exportDevTopic(queryWrapper);
		//devTopicList.forEach(devTopic -> {
		//	devTopic.setTypeName(DictCache.getValue(DictEnum.YES_NO, DevTopic.getType()));
		//});
		return devTopicList;
	}

}
