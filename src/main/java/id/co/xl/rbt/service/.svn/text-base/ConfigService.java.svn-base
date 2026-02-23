package id.co.xl.rbt.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import id.co.xl.rbt.model.Config;
import id.co.xl.rbt.mybatis.mapper.ConfigMapper;

@Service
public class ConfigService {
	private static final Logger logger = LoggerFactory.getLogger(ConfigService.class);

	
	@Autowired	
	ConfigMapper configMapper;
	
	//@Qualifier("rbtuserJdbcTemplate")
	//private JdbcTemplate rbtuserTemplate;
	
	private static final String CONFIG_CHANNEL_WEB_MOBILE = "webmobile";
	private static final String CONFIG_CHANNEL_ALL = "all";
			
	private Config getConfigValue(String mychannel, String myname){	
		logger.info("getConfigValue myname={} mychannel={}",myname,mychannel);
		return configMapper.selectConfigValue(mychannel, myname);
	}
	
	@Cacheable("Config")
	public Config getConfigValueWebMobile(String name){
		//logger.info("getConfigValueWebMobile name="+name);
		return getConfigValue(CONFIG_CHANNEL_WEB_MOBILE, name);
	}
	
	@Cacheable("ConfigAll")
	public Config getConfigValueFromChannelAll(String name){
		//logger.info("getConfigValueFromChannelAll name="+name);
		return getConfigValue(CONFIG_CHANNEL_ALL, name);
	}
	
}
