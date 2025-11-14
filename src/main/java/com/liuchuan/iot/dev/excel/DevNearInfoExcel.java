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
package com.liuchuan.iot.dev.excel;


import lombok.Data;

import java.util.Date;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;
import java.io.Serializable;
import java.io.Serial;


/**
 * 设备最近信息 Excel实体类
 *
 * @author LiuChuan
 * @since 2024-08-24
 */
@Data
@ColumnWidth(25)
@HeadRowHeight(20)
@ContentRowHeight(18)
public class DevNearInfoExcel implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	/**
	 * ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("ID")
	private Long devId;
	/**
	 * 设备对接码
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备对接码")
	private String devApiCode;
	/**
	 * 设备名称
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备名称")
	private String devName;
	/**
	 * 设备类型
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备类型")
	private String deviceType;
	/**
	 * 设备型号
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备型号")
	private String deviceModel;
	/**
	 * 设备编号
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备编号")
	private String devCode;
	/**
	 * 设备状态，1：在线，2：下线，3，创建，0:删除
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备状态，1：在线，2：下线，3，创建，0:删除")
	private String deviceStatus;
	/**
	 * 业务状态
	 */
	@ColumnWidth(20)
	@ExcelProperty("业务状态")
	private String workStatus;
	/**
	 * 标签
	 */
	@ColumnWidth(20)
	@ExcelProperty("标签")
	private String deviceLabel;
	/**
	 * 品类ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("品类ID")
	private Long categoryId;
	/**
	 * 产品id
	 */
	@ColumnWidth(20)
	@ExcelProperty("产品id")
	private Long productId;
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
	/**
	 * 品类名称
	 */
	@ColumnWidth(20)
	@ExcelProperty("品类名称")
	private String categoryName;
	/**
	 * 产品名称
	 */
	@ColumnWidth(20)
	@ExcelProperty("产品名称")
	private String productName;
	/**
	 * 最近接收的值
	 */
	@ColumnWidth(20)
	@ExcelProperty("最近接收的值")
	private String lastValue;
	/**
	 * 最近消息时间
	 */
	@ColumnWidth(20)
	@ExcelProperty("最近消息时间")
	private Date lastMsgtime;
	/**
	 * 最近报警
	 */
	@ColumnWidth(20)
	@ExcelProperty("最近报警")
	private String lastAlarminfo;
	/**
	 * 最近工单
	 */
	@ColumnWidth(20)
	@ExcelProperty("最近工单")
	private String lastWorkorder;
	/**
	 * 维保日期
	 */
	@ColumnWidth(20)
	@ExcelProperty("维保日期")
	private Date maintenanceDate;
	/**
	 * 最近巡检
	 */
	@ColumnWidth(20)
	@ExcelProperty("最近巡检")
	private String lastPatrol;

}
