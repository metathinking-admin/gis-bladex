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
package com.liuchuan.iot.data.excel;


import lombok.Data;

import java.util.Date;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;
import java.io.Serializable;
import java.io.Serial;


/**
 * 数据记录 Excel实体类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Data
@ColumnWidth(25)
@HeadRowHeight(20)
@ContentRowHeight(18)
public class DevTagdataExcel implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	/**
	 * device_id+tagid+yyyyMMddHHmmss
	 */
	@ColumnWidth(20)
	@ExcelProperty("device_id+tagid+yyyyMMddHHmmss")
	private String tagdataId;
	/**
	 * 数据标签
	 */
	@ColumnWidth(20)
	@ExcelProperty("数据标签")
	private String tagCode;
	/**
	 * 数据值
	 */
	@ColumnWidth(20)
	@ExcelProperty("数据值")
	private String tagValue;
	/**
	 * 记录对应的时间
	 */
	@ColumnWidth(20)
	@ExcelProperty("记录对应的时间")
	private Date recordTime;
	/**
	 * 设备id
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备id")
	private Long devId;
	/**
	 * 设备编号，IMEI号
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备编号，IMEI号")
	private String devCode;
	/**
	 * 数据状态
	 */
	@ColumnWidth(20)
	@ExcelProperty("数据状态")
	private Integer tagStatus;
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
	 * 单位id
	 */
	@ColumnWidth(20)
	@ExcelProperty("单位id")
	private Long orgId;

}
