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
 * 设备故障信息 实体类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Data
@TableName("dev_fault")
@Schema(description = "DevFault对象")
public class DevFaultEntity implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;
	/**
	 * 主键
	 */
	@JsonSerialize(using = ToStringSerializer.class)
	@Schema(description = "主键")
	@TableId(value = "fault_id", type = IdType.ASSIGN_ID)
	private Long id;


	/**
	 * 故障名称
	 */
	@Schema(description = "故障名称")
	private String faultName;
	/**
	 * 故障类型
	 */
	@Schema(description = "故障类型")
	private String faultType;
	/**
	 * 设备ID
	 */
	@Schema(description = "设备ID")
	private Long devId;
	/**
	 * 设备代码
	 */
	@Schema(description = "设备代码")
	private String devCode;
	/**
	 * 设备名称
	 */
	@Schema(description = "设备名称")
	private String devName;
	/**
	 * 故障时间
	 */
	@Schema(description = "故障时间")
	private Date faultTime;
	/**
	 * 故障状态
	 */
	@Schema(description = "故障状态")
	private String faultStatus;
	/**
	 * 报警ID
	 */
	@Schema(description = "报警ID")
	private Long alarmId;
	/**
	 * 工单ID
	 */
	@Schema(description = "工单ID")
	private Long workorderId;
	/**
	 * 巡检ID
	 */
	@Schema(description = "巡检ID")
	private Long patrolId;
	/**
	 * 备注
	 */
	@Schema(description = "备注")
	private String beizhu;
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
