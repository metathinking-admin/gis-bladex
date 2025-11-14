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
package com.liuchuan.iot.workorder.excel;


import lombok.Data;

import java.util.Date;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;
import java.io.Serializable;
import java.io.Serial;


/**
 * 工单日志 Excel实体类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Data
@ColumnWidth(25)
@HeadRowHeight(20)
@ContentRowHeight(18)
public class WorkorderLogExcel implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	/**
	 * 工单id
	 */
	@ColumnWidth(20)
	@ExcelProperty("工单id")
	private String orderId;
	/**
	 * 工单名称
	 */
	@ColumnWidth(20)
	@ExcelProperty("工单名称")
	private String orderName;
	/**
	 * 工单类型
	 */
	@ColumnWidth(20)
	@ExcelProperty("工单类型")
	private String orderType;
	/**
	 * 工单状态
	 */
	@ColumnWidth(20)
	@ExcelProperty("工单状态")
	private String orderStatus;
	/**
	 * 设备id
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备id")
	private Long devId;
	/**
	 * 设备代码
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备代码")
	private String devCode;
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
	 * 厂商id
	 */
	@ColumnWidth(20)
	@ExcelProperty("厂商id")
	private Long csId;
	/**
	 * 流程id
	 */
	@ColumnWidth(20)
	@ExcelProperty("流程id")
	private Long flowId;
	/**
	 * 结束时间
	 */
	@ColumnWidth(20)
	@ExcelProperty("结束时间")
	private Date endTime;
	/**
	 * 开始时间
	 */
	@ColumnWidth(20)
	@ExcelProperty("开始时间")
	private Date beginTime;
	/**
	 * 报警id，多个报警;隔开
	 */
	@ColumnWidth(20)
	@ExcelProperty("报警id，多个报警;隔开")
	private String alarmTotalIds;
	/**
	 * 工单信息
	 */
	@ColumnWidth(20)
	@ExcelProperty("工单信息")
	private String infos;
	/**
	 * 备注
	 */
	@ColumnWidth(20)
	@ExcelProperty("备注")
	private String beizhu;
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
	 * 工单日志id
	 */
	@ColumnWidth(20)
	@ExcelProperty("工单日志id")
	private Long orderLogId;

}
