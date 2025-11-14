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
package com.liuchuan.iot.dev.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serial;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import java.io.Serializable;

/**
 * 产品信息 实体类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Data
@TableName("dev_product")
@Schema(description = "DevProduct对象")
public class DevProductEntity implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;
	/**
	 * 主键
	 */
	@JsonSerialize(using = ToStringSerializer.class)
	@Schema(description = "主键")
	@TableId(value = "product_id", type = IdType.ASSIGN_ID)
	private Long id;


	/**
	 * 产品名称
	 */
	@Schema(description = "产品名称")
	private String productName;
	/**
	 * 产品代码
	 */
	@Schema(description = "产品代码")
	private String productCode;
	/**
	 * 密钥
	 */
	@Schema(description = "密钥")
	private String productKey;
	/**
	 * 产品图片
	 */
	@Schema(description = "产品图片")
	private byte[] productImage;
	/**
	 * 设备类型
	 */
	@Schema(description = "设备类型")
	private String deviceType;
	/**
	 * 连接协议
	 */
	@Schema(description = "连接协议")
	private String protocolId;
	/**
	 * 联网方式
	 */
	@Schema(description = "联网方式")
	private String network;
	/**
	 * 数据格式
	 */
	@Schema(description = "数据格式")
	private String dataFormat;
	/**
	 * 数据状态
	 */
	@Schema(description = "数据状态")
	private String dataStatus;
	/**
	 * 是否动态注册
	 */
	@Schema(description = "是否动态注册")
	private Integer isRegister;
	/**
	 * 产商ID
	 */
	@Schema(description = "产商ID")
	private Long csId;
	/**
	 * 产品型号
	 */
	@Schema(description = "产品型号")
	private String productModel;
	/**
	 * 产品描述
	 */
	@Schema(description = "产品描述")
	private String productInfo;
	/**
	 * 产品规格
	 */
	@Schema(description = "产品规格")
	private String specification;
	/**
	 * 技术参数
	 */
	@Schema(description = "技术参数")
	private String productParam;
	/**
	 * 租户ID
	 */
	@Schema(description = "租户ID")
	private String tenantId;
	/**
	 * 是否已删除
	 */
	@Schema(description = "是否已删除")
	private Integer isDeleted;
	/**
	 * 品类ID
	 */
	@Schema(description = "品类ID")
	private Long categoryId;
	/**
	 * 维保周期
	 */
	@Schema(description = "维保周期")
	private Integer maintenance;

	@Schema(description = "品类名称")
	@TableField(exist = false)
	private String categoryName;

	@Schema(description = "厂商名称")
	@TableField(exist = false)
	private String csName;
	@Schema(description = "更新时间")
	@TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
	private LocalDateTime updateTime;

	@Schema(description = "创建时间")
	@TableField(value = "create_time", fill = FieldFill.INSERT)
	private LocalDateTime createTime;

	@Schema(description = "部门")
	@TableField(value = "create_dept", fill = FieldFill.INSERT)
	private Long createDept;

	@Schema(description = "创建用户")
	@TableField(value = "create_user", fill = FieldFill.INSERT)
	private Long createUser;

	@Schema(description = "更新用户")
	@TableField(value = "update_user", fill = FieldFill.INSERT_UPDATE)
	private Long updateUser;

	@Schema(description = "状态")
	@TableField(value = "status", fill = FieldFill.INSERT)
	private Integer status;
}
