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
 * 产品信息 Excel实体类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Data
@ColumnWidth(25)
@HeadRowHeight(20)
@ContentRowHeight(18)
public class DevProductExcel implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	/**
	 * 产品ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("产品ID")
	private Long productId;
	/**
	 * 产品名称
	 */
	@ColumnWidth(20)
	@ExcelProperty("产品名称")
	private String productName;
	/**
	 * 产品代码
	 */
	@ColumnWidth(20)
	@ExcelProperty("产品代码")
	private String productCode;
	/**
	 * 密钥
	 */
	@ColumnWidth(20)
	@ExcelProperty("密钥")
	private String productKey;
	/**
	 * 产品图片
	 */
	@ColumnWidth(20)
	@ExcelProperty("产品图片")
	private byte[] productImage;
	/**
	 * 设备类型
	 */
	@ColumnWidth(20)
	@ExcelProperty("设备类型")
	private String deviceType;
	/**
	 * 连接协议
	 */
	@ColumnWidth(20)
	@ExcelProperty("连接协议")
	private String protocolId;
	/**
	 * 联网方式
	 */
	@ColumnWidth(20)
	@ExcelProperty("联网方式")
	private String network;
	/**
	 * 数据格式
	 */
	@ColumnWidth(20)
	@ExcelProperty("数据格式")
	private String dataFormat;
	/**
	 * 数据状态
	 */
	@ColumnWidth(20)
	@ExcelProperty("数据状态")
	private String dataStatus;
	/**
	 * 是否动态注册
	 */
	@ColumnWidth(20)
	@ExcelProperty("是否动态注册")
	private Integer isRegister;
	/**
	 * 产商ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("产商ID")
	private Long csId;
	/**
	 * 产品型号
	 */
	@ColumnWidth(20)
	@ExcelProperty("产品型号")
	private String productModel;
	/**
	 * 产品描述
	 */
	@ColumnWidth(20)
	@ExcelProperty("产品描述")
	private String productInfo;
	/**
	 * 产品规格
	 */
	@ColumnWidth(20)
	@ExcelProperty("产品规格")
	private String specification;
	/**
	 * 技术参数
	 */
	@ColumnWidth(20)
	@ExcelProperty("技术参数")
	private String productParam;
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
	 * 品类ID
	 */
	@ColumnWidth(20)
	@ExcelProperty("品类ID")
	private Long categoryId;
	/**
	 * 维保周期
	 */
	@ColumnWidth(20)
	@ExcelProperty("维保周期")
	private Integer maintenance;

}
