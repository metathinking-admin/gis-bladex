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
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serial;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.lang.Double;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import scala.util.parsing.json.JSONFormat;

import java.io.Serializable;

/**
 * 设备列表 实体类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Data
@TableName("dev_baseinfo")
@Schema(description = "DevBaseinfo对象")
public class DevBaseinfoEntity implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;
	/**
	 * 主键
	 */
	@JsonSerialize(using = ToStringSerializer.class)
	@Schema(description = "主键")
	@TableId(value = "dev_id", type = IdType.ASSIGN_ID)
	private Long id;


	/**
	 * 设备对接码
	 */
	@Schema(description = "设备对接码")
	private String devApiCode;
	/**
	 * 设备名称
	 */
	@Schema(description = "设备名称")
	private String devName;
	/**
	 * 设备类型
	 */
	@Schema(description = "设备类型")
	private String deviceType;
	/**
	 * 设备型号
	 */
	@Schema(description = "设备型号")
	private String deviceModel;
	/**
	 * 设备编号
	 */
	@Schema(description = "设备编号")
	private String devCode;
	/**
	 * 设备状态，1：在线，2：下线，3，创建，0:删除
	 */
	@Schema(description = "设备状态，1：在线，2：下线，3，创建，0:删除")
	private String deviceStatus;
	/**
	 * 业务状态
	 */
	@Schema(description = "业务状态")
	private String workStatus;
	/**
	 * 标签
	 */
	@Schema(description = "标签")
	private String deviceLabel;
	/**
	 * 设备描述
	 */
	@Schema(description = "设备描述")
	private String infos;
	/**
	 * 软件版本
	 */
	@Schema(description = "软件版本")
	private String softVersion;
	/**
	 * 通讯协议
	 */
	@Schema(description = "通讯协议")
	private String protocolId;
	/**
	 * 出厂日期
	 */
	@Schema(description = "出厂日期")
	@JsonFormat(shape= JsonFormat.Shape.STRING,pattern = "yyyy-MM-dd")
	private LocalDate productDate;
	/**
	 * 使用日期
	 */
	@Schema(description = "使用日期")
	@JsonFormat(shape= JsonFormat.Shape.STRING,pattern = "yyyy-MM-dd")
	private LocalDate useDate;
	/**
	 * 分组id
	 */
	@Schema(description = "分组id")
	private String groupId;
	/**
	 * 品类ID
	 */
	@Schema(description = "品类ID")
	private Long categoryId;
	/**
	 * 厂商ID
	 */
	@Schema(description = "厂商ID")
	private Long csId;
	/**
	 * 是否启用
	 */
	@Schema(description = "是否启用")
	private Integer isUse;
	/**
	 * 产品id
	 */
	@Schema(description = "产品id")
	private Long productId;
	/**
	 * 项目ID
	 */
	@Schema(description = "项目ID")
	private Long projId;
	/**
	 * 建设单位ID
	 */
	@Schema(description = "建设单位ID")
	private Long orgId;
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
	 * X坐标
	 */
	@Schema(description = "X坐标")
	private Double x;
	/**
	 * Y坐标
	 */
	@Schema(description = "Y坐标")
	private Double y;
	/**
	 * 维保周期(月)
	 */
	@Schema(description = "维保周期(月)")
	private String maintenance;

	@Schema(description = "更新时间")
	@TableField(value = "update_time", fill = FieldFill.UPDATE)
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

	@Schema(description = "产品名称")
	@TableField(exist = false)
	private String productName;

	private String devParams;
	private String devUseTo;
	private String devGongNeng;
	private String admin;

}
