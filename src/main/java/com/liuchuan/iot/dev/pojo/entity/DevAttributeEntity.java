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

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serial;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import java.io.Serializable;

/**
 * 功能属性 实体类
 *
 * @author LiuChuan
 * @since 2024-08-08
 */
@Data
@TableName("dev_attribute")
@Schema(description = "DevAttribute对象")
public class DevAttributeEntity implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;
	/**
	 * 主键
	 */
	@JsonSerialize(using = ToStringSerializer.class)
	@Schema(description = "主键")
	@TableId(value = "attr_id", type = IdType.ASSIGN_ID)
	private Long id;


	/**
	 * 属性名称
	 */
	@Schema(description = "属性名称")
	private String attrName;
	/**
	 * 属性标识
	 */
	@Schema(description = "属性标识")
	private String attrLabel;
	/**
	 * 数据类型
	 */
	@Schema(description = "数据类型")
	private String dataType;
	/**
	 * 数据类型参数
	 */
	@Schema(description = "数据类型参数")
	private String dataParam;
	/**
	 * 访问权限
	 */
	@Schema(description = "访问权限")
	private String dataRight;
	/**
	 * 是否必选
	 */
	@Schema(description = "是否必选")
	private String isRequired;
	/**
	 * 描述
	 */
	@Schema(description = "描述")
	private String dataInfos;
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
	 * 属性状态1:草稿2:已发布 3:删除
	 */
	@Schema(description = "属性状态1:草稿2:已发布 3:删除")
	private String dataStatus;

}
