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
package com.liuchuan.iot.data.alarm.pojo.entity;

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
 * 报警统计 实体类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Data
@TableName("alarm_total")
@Schema(description = "AlarmTotal对象")
public class AlarmTotalEntity implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;
	/**
	 * 主键
	 */
	@JsonSerialize(using = ToStringSerializer.class)
	@Schema(description = "主键")
	@TableId(value = "alarm_total_id", type = IdType.ASSIGN_ID)
	private Long id;


	/**
	 * 设备id
	 */
	@Schema(description = "设备id")
	private Long devId;
	/**
	 * 设备编号
	 */
	@Schema(description = "设备编号")
	private String devCode;
	/**
	 * 报警类型id
	 */
	@Schema(description = "报警类型id")
	private Long alarmtypeId;
	/**
	 * 报警信息
	 */
	@Schema(description = "报警信息")
	private String alarmInfo;
	/**
	 * 最后报警时间
	 */
	@Schema(description = "最后报警时间")
	private LocalDateTime lastAlarmTime;
	/**
	 * 报警原始数据
	 */
	@Schema(description = "报警原始数据")
	private String alarmData;
	/**
	 * 首次报警时间
	 */
	@Schema(description = "首次报警时间")
	private LocalDateTime firstAlarmTime;
	/**
	 * 报警状态,0,创建1结束
	 */
	@Schema(description = "报警状态,0,创建1结束")
	private String alarmstatus;
	/**
	 * 工单状态，-3没有工单，0，已创建，1，流程中，2已完成，3，已复核，-2，不创建工单
	 */
	@Schema(description = "工单状态，-3没有工单，0，已创建，1，流程中，2已完成，3，已复核，-2，不创建工单")
	private String workstatus;
	/**
	 * 工单编号
	 */
	@Schema(description = "工单编号")
	private String workid;
	/**
	 * 报警类型
	 */
	@Schema(description = "报警类型")
	private String alarmType;
	/**
	 * 单位id
	 */
	@Schema(description = "单位id")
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

	@Schema(description = "产品名称")
	private String productName;

	@Schema(description = "设备名称")
	private String devName;

	/**
	 * 厂商id
	 */
	@Schema(description = "厂商id")
	private Long csId;
	/**
	 * 产品id
	 */
	@Schema(description = "产品id")
	private Long productId;

}
