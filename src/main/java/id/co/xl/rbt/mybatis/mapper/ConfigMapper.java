package id.co.xl.rbt.mybatis.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import id.co.xl.rbt.model.Config;

@Mapper
public interface ConfigMapper {
	
	@Select("select channel, header, name, value, description from rbtuser.rbt_config where channel=#{mychannel} and name=#{name}")
	public Config selectConfigValue(@Param("mychannel") String mychannel, @Param("name") String name);
		
}
