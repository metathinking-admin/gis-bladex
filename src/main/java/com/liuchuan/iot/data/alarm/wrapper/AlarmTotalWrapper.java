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
package com.liuchuan.iot.data.alarm.wrapper;

import org.springblade.core.mp.support.BaseEntityWrapper;
import org.springblade.core.tool.utils.BeanUtil;
import com.liuchuan.iot.data.alarm.pojo.entity.AlarmTotalEntity;
import com.liuchuan.iot.data.alarm.pojo.vo.AlarmTotalVO;
import java.util.Objects;

/**
 * 报警统计 包装类,返回视图层所需的字段
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
public class AlarmTotalWrapper extends BaseEntityWrapper<AlarmTotalEntity, AlarmTotalVO>  {

	public static AlarmTotalWrapper build() {
		return new AlarmTotalWrapper();
 	}

	@Override
	public AlarmTotalVO entityVO(AlarmTotalEntity alarmTotal) {
		AlarmTotalVO alarmTotalVO = Objects.requireNonNull(BeanUtil.copyProperties(alarmTotal, AlarmTotalVO.class));

		//User createUser = UserCache.getUser(alarmTotal.getCreateUser());
		//User updateUser = UserCache.getUser(alarmTotal.getUpdateUser());
		//alarmTotalVO.setCreateUserName(createUser.getName());
		//alarmTotalVO.setUpdateUserName(updateUser.getName());

		return alarmTotalVO;
	}


}
