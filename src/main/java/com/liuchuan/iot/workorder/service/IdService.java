package com.liuchuan.iot.workorder.service;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import org.springframework.stereotype.Service;

@Service
public class IdService {

	private final Snowflake snowflake;

	public IdService() {
		long workerId = 1;
		long datacenterId = 1;
		this.snowflake = IdUtil.getSnowflake(workerId, datacenterId);
	}

	public long generateId() {
		return snowflake.nextId();
	}


}
