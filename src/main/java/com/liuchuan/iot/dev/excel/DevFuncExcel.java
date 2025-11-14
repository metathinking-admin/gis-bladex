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
 * 设备功能 Excel实体类
 *
 * @author LiuChuan
 * @since 2024-08-09
 */
@Data
@ColumnWidth(25)
@HeadRowHeight(20)
@ContentRowHeight(18)
public class DevFuncExcel implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	/**
	 * 功能ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("功能ID")
	private Long funcId;
	/**
	 * 功能名称
	 */
	@ColumnWidth(20)
	@ExcelProperty("功能名称")
	private String funcName;
	/**
	 * 标识符
	 */
	@ColumnWidth(20)
	@ExcelProperty("标识符")
	private String funcLabel;
	/**
	 * 功能类型(属性、命令、事件)
	 */
	@ColumnWidth(20)
	@ExcelProperty("功能类型(属性、命令、事件)")
	private String funcType;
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
	private String funcInfos;
	/**
	 * 数据定义
	 */
	@ColumnWidth(20)
	@ExcelProperty("数据定义")
	private String dataParam;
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
	 * 功能状态1:草稿2:已发布 3:删除
	 */
	@ColumnWidth(20)
	@ExcelProperty("功能状态1:草稿2:已发布 3:删除")
	private String funcStatus;
	/**
	 * 数据类型
	 */
	@ColumnWidth(20)
	@ExcelProperty("数据类型")
	private String dataType;
	/**
	 * 事件类型(信息、告警、故障)
	 */
	@ColumnWidth(20)
	@ExcelProperty("事件类型(信息、告警、故障)")
	private String eventType;
	/**
	 * 输出参数
	 */
	@ColumnWidth(20)
	@ExcelProperty("输出参数")
	private String outParam;
	/**
	 * 是否异步
	 */
	@ColumnWidth(20)
	@ExcelProperty("是否异步")
	private String isAsync;
	/**
	 * 访问权限
	 */
	@ColumnWidth(20)
	@ExcelProperty("访问权限")
	private String dataRight;

}
