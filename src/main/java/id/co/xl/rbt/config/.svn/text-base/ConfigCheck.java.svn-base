package id.co.xl.rbt.config;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Component;

@Component
public class ConfigCheck {
	private static final Logger logger = LoggerFactory.getLogger(ConfigCheck.class);
			
	@Autowired CacheManager cacheManager;
	
	@PostConstruct
    public void init(){
		logger.info("Using cache manager: {}", cacheManager.getClass().getName());
	}
}
