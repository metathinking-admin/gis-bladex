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
package com.liuchuan.iot.data.alarm.excel;


import lombok.Data;

import java.util.Date;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;
import java.io.Serializable;
import java.io.Serial;


/**
 * 报警列表 Excel实体类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Data
@ColumnWidth(25)
@HeadRowHeight(20)
@ContentRowHeight(18)
public class AlarmListExcel implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	/**
	 * 报警id
	 */
	@ColumnWidth(20)
	@ExcelProperty("报警id")
	private Long alarmId;
	/**
	 * 报警类型id
	 */
	@ColumnWidth(20)
	@ExcelProperty("报警类型id")
	private Long alarmtypeId;
	/**
	 * 报警类型
	 */
	@ColumnWidth(20)
	@ExcelProperty("报警类型")
	private String alarmType;
	/**
	 * 状态，0，创建
	 */
	@ColumnWidth(20)
	@ExcelProperty("状态，0，创建")
	private String alarmStatus;
	/**
	 * 报警信息
	 */
	@ColumnWidth(20)
	@ExcelProperty("报警信息")
	private String alarmInfo;
	/**
	 * 报警时间
	 */
	@ColumnWidth(20)
	@ExcelProperty("报警时间")
	private Date alarmTime;
	/**
	 * 报警原始数据
	 */
	@ColumnWidth(20)
	@ExcelProperty("报警原始数据")
	private String alarmData;
	/**
	 * 设备id
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备id")
	private Long devId;
	/**
	 * 设备编号
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备编号")
	private String devCode;
	/**
	 * 厂商id
	 */
	@ColumnWidth(20)
	@ExcelProperty("厂商id")
	private Long csId;
	/**
	 * 产品id
	 */
	@ColumnWidth(20)
	@ExcelProperty("产品id")
	private Long productId;
	/**
	 * 单位id
	 */
	@ColumnWidth(20)
	@ExcelProperty("单位id")
	private Long orgId;
	/**
	 * 租户ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("租户ID")
	private String tenantId;
	/**
	 * 是否已删除
	 */
	@ColumnWidth(20)
	@ExcelProperty("是否已删除")
	private Integer isDeleted;

}
