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
import com.liuchuan.FastJsonTypeHandler;
import com.liuchuan.JSONTypeHandler;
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
 * 设备功能 实体类
 *
 * @author LiuChuan
 * @since 2024-08-09
 */
@Data
@TableName("dev_func")
@Schema(description = "DevFunc对象")
public class DevFuncEntity implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;
	/**
	 * 主键
	 */
	@JsonSerialize(using = ToStringSerializer.class)
	@Schema(description = "主键")
	@TableId(value = "func_id", type = IdType.ASSIGN_ID)
	private Long id;


	/**
	 * 功能名称
	 */
	@Schema(description = "功能名称")
	private String funcName;
	/**
	 * 标识符
	 */
	@Schema(description = "标识符")
	private String funcLabel;
	/**
	 * 功能类型(属性、命令、事件)
	 */
	@Schema(description = "功能类型(属性、命令、事件)")
	private String funcType;
	/**
	 * 是否必选
	 */
	@Schema(description = "是否必选")
	private String isRequired;
	/**
	 * 描述
	 */
	@Schema(description = "描述")
	private String funcInfos;
	/**
	 * 数据定义
	 */
	@Schema(description = "数据定义")
	@TableField(typeHandler = JSONTypeHandler.class)
	private String dataParam;
	/**
	 * 关联ID
	 */
	@Schema(description = "关联ID")
	private Long devId;
	/**
	 * 关联类型
	 */
	@Schema(description = "关联类型")
	private String devType;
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
	 * 功能状态1:草稿2:已发布 3:删除
	 */
	@Schema(description = "功能状态1:草稿2:已发布 3:删除")
	private String funcStatus;
	/**
	 * 数据类型
	 */
	@Schema(description = "数据类型")
	private String dataType;
	/**
	 * 事件类型(信息、告警、故障)
	 */
	@Schema(description = "事件类型(信息、告警、故障)")
	private String eventType;
	/**
	 * 输出参数
	 */
	@Schema(description = "输出参数")
	@TableField(typeHandler = JSONTypeHandler.class)
	private String outParam;
	/**
	 * 是否异步
	 */
	@Schema(description = "是否异步")
	private String isAsync;
	/**
	 * 访问权限
	 */
	@Schema(description = "访问权限")
	private String dataRight;

	@Schema(description = "输入参数")
	@TableField(typeHandler = JSONTypeHandler.class)
	private String inParam;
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
