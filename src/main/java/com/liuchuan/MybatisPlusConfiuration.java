package com.liuchuan;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springblade.core.secure.utils.AuthUtil;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

/**
 * @Author 金伦虎
 * @Date 2021/12/6 15:53
 * @Version 1.0
 */
@Configuration
public class MybatisPlusConfiuration implements MetaObjectHandler {

	@Override
	public void insertFill(MetaObject metaObject) {
		this.setFieldValByName("createTime", LocalDateTime.now(),metaObject);
		this.setFieldValByName("updateTime", LocalDateTime.now(),metaObject);
		this.setFieldValByName("status", 0,metaObject);
		if(null!=AuthUtil.getUserId()){
			this.setFieldValByName("createUser", AuthUtil.getUser().getUserId(),metaObject);
		}

		this.setFieldValByName("tenantId", AuthUtil.getTenantId(),metaObject);
		if(null!=AuthUtil.getDeptId()){
			this.setFieldValByName("createDept", Long.parseLong(AuthUtil.getDeptId()),metaObject);

		}

	}

	@Override
	public void updateFill(MetaObject metaObject) {
		this.setFieldValByName("updateTime", LocalDateTime.now(),metaObject);
		if(null!=AuthUtil.getUserId()){
			this.setFieldValByName("updateUser", AuthUtil.getUser().getUserId(),metaObject);
		}
	}
}
