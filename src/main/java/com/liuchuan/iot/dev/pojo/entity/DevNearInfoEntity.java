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
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import java.io.Serializable;

/**
 * 设备最近信息 实体类
 *
 * @author LiuChuan
 * @since 2024-08-24
 */
@Data
@TableName("dev_near_info")
@Schema(description = "DevNearInfo对象")
public class DevNearInfoEntity implements Serializable {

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
	 * 品类ID
	 */
	@Schema(description = "品类ID")
	private Long categoryId;
	/**
	 * 产品id
	 */
	@Schema(description = "产品id")
	private Long productId;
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
	 * 品类名称
	 */
	@Schema(description = "品类名称")
	private String categoryName;
	/**
	 * 产品名称
	 */
	@Schema(description = "产品名称")
	private String productName;
	/**
	 * 最近接收的值
	 */
	@Schema(description = "最近接收的值")
	private String lastData;
	/**
	 * 最近消息时间
	 */
	@Schema(description = "最近消息时间")
	private LocalDateTime lastMsgtime;
	/**
	 * 最近报警
	 */
	@Schema(description = "最近报警")
	private String lastAlarminfo;
	/**
	 * 最近工单
	 */
	@Schema(description = "最近工单")
	private String lastWorkorder;
	/**
	 * 维保日期
	 */
	@Schema(description = "维保日期")
	private LocalDate maintenanceDate;
	/**
	 * 最近巡检
	 */
	@Schema(description = "最近巡检")
	private String lastPatrol;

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
