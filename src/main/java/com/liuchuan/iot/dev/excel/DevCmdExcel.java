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
 * 设备功能命令 Excel实体类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Data
@ColumnWidth(25)
@HeadRowHeight(20)
@ContentRowHeight(18)
public class DevCmdExcel implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	/**
	 * 命令ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("命令ID")
	private Long cmdId;
	/**
	 * 命令名称
	 */
	@ColumnWidth(20)
	@ExcelProperty("命令名称")
	private String cmdName;
	/**
	 * 标识符
	 */
	@ColumnWidth(20)
	@ExcelProperty("标识符")
	private String cmdLabel;
	/**
	 * 是否异步
	 */
	@ColumnWidth(20)
	@ExcelProperty("是否异步")
	private String isAsync;
	/**
	 * 是否必选
	 */
	@ColumnWidth(20)
	@ExcelProperty("是否必选")
	private String isRequired;
	/**
	 * 描述
	 */
	@ColumnWidth(20)
	@ExcelProperty("描述")
	private String dataInfos;
	/**
	 * 输入参数
	 */
	@ColumnWidth(20)
	@ExcelProperty("输入参数")
	private String inParam;
	/**
	 * 输出参数
	 */
	@ColumnWidth(20)
	@ExcelProperty("输出参数")
	private String outParam;
	/**
	 * 关联ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("关联ID")
	private Long devId;
	/**
	 * 关联类型
	 */
	@ColumnWidth(20)
	@ExcelProperty("关联类型")
	private String devType;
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
	 * 命令状态1:草稿2:已发布 3:删除
	 */
	@ColumnWidth(20)
	@ExcelProperty("命令状态1:草稿2:已发布 3:删除")
	private String cmdStatus;

}
