package com.liuchuan;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedTypes;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@MappedTypes(Object.class)
public class JSONTypeHandler extends BaseTypeHandler<Object> {
	private static final JSONObject jsonObject = new JSONObject();

	@Override
	public void setNonNullParameter(PreparedStatement ps, int i, Object parameter, JdbcType jdbcType) throws SQLException {
		//jsonObject.setType("json");
		String json =null;
		if(null==parameter||parameter.equals("")){
			//jsonObject..setValue(null);

		}else{
		//	String json ="";
			if(parameter instanceof String){
				Object a= JSON.parse((String)parameter);
				json = JSONObject.toJSONString(a);
			}
			else{
				json = JSONObject.toJSONString(parameter);
			}

		}
		ps.setObject(i, json);
	}

	@Override
	public Object getNullableResult(ResultSet resultSet, String s) throws SQLException {
		return resultSet.getString(s);
	}

	@Override
	public Object getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
		return rs.getString(columnIndex);
	}

	@Override
	public Object getNullableResult(CallableStatement callableStatement, int i) throws SQLException {
		return callableStatement.getString(i);
	}



}
