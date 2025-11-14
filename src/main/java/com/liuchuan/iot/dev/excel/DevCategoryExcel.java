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
 * 设备品类 Excel实体类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Data
@ColumnWidth(25)
@HeadRowHeight(20)
@ContentRowHeight(18)
public class DevCategoryExcel implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	/**
	 * 品类ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("品类ID")
	private Long categoryId;
	/**
	 * 品类代码
	 */
	@ColumnWidth(20)
	@ExcelProperty("品类代码")
	private String categoryCode;
	/**
	 * 品类名称
	 */
	@ColumnWidth(20)
	@ExcelProperty("品类名称")
	private String categoryName;
	/**
	 * 品类行业
	 */
	@ColumnWidth(20)
	@ExcelProperty("品类行业")
	private String categoryTrade;
	/**
	 * 品类场景
	 */
	@ColumnWidth(20)
	@ExcelProperty("品类场景")
	private String categoryScene;
	/**
	 * 品类图片
	 */
	@ColumnWidth(20)
	@ExcelProperty("品类图片")
	private byte[] categoryImage;
	/**
	 * 发布状态
	 */
	@ColumnWidth(20)
	@ExcelProperty("发布状态")
	private String publishStatus;
	/**
	 * 序号
	 */
	@ColumnWidth(20)
	@ExcelProperty("序号")
	private Integer orderNum;
	/**
	 * 品类说明
	 */
	@ColumnWidth(20)
	@ExcelProperty("品类说明")
	private String description;
	/**
	 * 其他说明
	 */
	@ColumnWidth(20)
	@ExcelProperty("其他说明")
	private String others;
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
