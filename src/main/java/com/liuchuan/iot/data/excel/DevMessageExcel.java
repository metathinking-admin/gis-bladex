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
 * 设备消息 Excel实体类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Data
@ColumnWidth(25)
@HeadRowHeight(20)
@ContentRowHeight(18)
public class DevMessageExcel implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	/**
	 * ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("ID")
	private Long msgId;
	/**
	 * 产品ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("产品ID")
	private Long productId;
	/**
	 * 设备ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备ID")
	private Long devId;
	/**
	 * 设备名称
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备名称")
	private String deviceName;
	/**
	 * 消息记录时间
	 */
	@ColumnWidth(20)
	@ExcelProperty("消息记录时间")
	private Date recordTime;
	/**
	 * 设备代码
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备代码")
	private String devCode;
	/**
	 * topic
	 */
	@ColumnWidth(20)
	@ExcelProperty("topic")
	private String topic;
	/**
	 * 消息体
	 */
	@ColumnWidth(20)
	@ExcelProperty("消息体")
	private String msginfos;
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
