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
 * 报警统计 Excel实体类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Data
@ColumnWidth(25)
@HeadRowHeight(20)
@ContentRowHeight(18)
public class AlarmTotalExcel implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	/**
	 * ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("ID")
	private Long alarmTotalId;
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
	 * 报警类型id
	 */
	@ColumnWidth(20)
	@ExcelProperty("报警类型id")
	private Long alarmtypeId;
	/**
	 * 报警信息
	 */
	@ColumnWidth(20)
	@ExcelProperty("报警信息")
	private String alarmInfo;
	/**
	 * 最后报警时间
	 */
	@ColumnWidth(20)
	@ExcelProperty("最后报警时间")
	private Date lastAlarmTime;
	/**
	 * 报警原始数据
	 */
	@ColumnWidth(20)
	@ExcelProperty("报警原始数据")
	private String alarmData;
	/**
	 * 首次报警时间
	 */
	@ColumnWidth(20)
	@ExcelProperty("首次报警时间")
	private Date firstAlarmTime;
	/**
	 * 报警状态,0,创建1结束
	 */
	@ColumnWidth(20)
	@ExcelProperty("报警状态,0,创建1结束")
	private String alarmstatus;
	/**
	 * 工单状态，-3没有工单，0，已创建，1，流程中，2已完成，3，已复核，-2，不创建工单
	 */
	@ColumnWidth(20)
	@ExcelProperty("工单状态，-3没有工单，0，已创建，1，流程中，2已完成，3，已复核，-2，不创建工单")
	private String workstatus;
	/**
	 * 工单编号
	 */
	@ColumnWidth(20)
	@ExcelProperty("工单编号")
	private String workid;
	/**
	 * 报警类型
	 */
	@ColumnWidth(20)
	@ExcelProperty("报警类型")
	private String alarmType;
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
