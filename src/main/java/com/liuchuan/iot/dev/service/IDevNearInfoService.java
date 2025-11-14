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
import com.liuchuan.iot.dev.pojo.entity.DevNearInfoEntity;
import com.liuchuan.iot.dev.pojo.vo.DevNearInfoVO;
import com.liuchuan.iot.dev.excel.DevNearInfoExcel;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 设备最近信息 服务类
 *
 * @author LiuChuan
 * @since 2024-08-24
 */
public interface IDevNearInfoService extends IService<DevNearInfoEntity> {
	/**
	 * 自定义分页
	 *
	 * @param page
	 * @param devNearInfo
	 * @return
	 */
	IPage<DevNearInfoVO> selectDevNearInfoPage(IPage<DevNearInfoVO> page, DevNearInfoVO devNearInfo);


	/**
	 * 导出数据
	 *
	 * @param queryWrapper
	 * @return
	 */
	List<DevNearInfoExcel> exportDevNearInfo(Wrapper<DevNearInfoEntity> queryWrapper);

}
