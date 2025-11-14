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
 * 应急预案 Excel实体类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Data
@ColumnWidth(25)
@HeadRowHeight(20)
@ContentRowHeight(18)
public class AlarmPlanExcel implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	/**
	 * ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("ID")
	private Long planId;
	/**
	 * 预案名称
	 */
	@ColumnWidth(20)
	@ExcelProperty("预案名称")
	private String planName;
	/**
	 * 机构ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("机构ID")
	private Long orgId;
	/**
	 * 报警类型
	 */
	@ColumnWidth(20)
	@ExcelProperty("报警类型")
	private String alarmType;
	/**
	 * 产品ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("产品ID")
	private Long productId;
	/**
	 * 区域ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("区域ID")
	private Long groupId;
	/**
	 * 文件类型
	 */
	@ColumnWidth(20)
	@ExcelProperty("文件类型")
	private String fileType;
	/**
	 * 预案状态
	 */
	@ColumnWidth(20)
	@ExcelProperty("预案状态")
	private String planStatus;
	/**
	 * 预案版本
	 */
	@ColumnWidth(20)
	@ExcelProperty("预案版本")
	private String planVersion;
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
