package id.co.xl.rbt.controller.admin;

import java.text.DecimalFormat;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.cache.ehcache.EhCacheCache;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import net.sf.ehcache.statistics.StatisticsGateway;

@Controller
public class AdminInfoController {
	private static final Logger logger = LoggerFactory.getLogger(AdminInfoController.class);
			
	@Autowired CacheManager cacheManager;

	@RequestMapping("/admin/info/cache")
	@ResponseBody
	public String cacheInfo(){
		logger.info("Cache Info | Cache manager: {}", cacheManager.getClass().getName());
		DecimalFormat df = new DecimalFormat("#"); 
		for(String cacheName: cacheManager.getCacheNames()){
			EhCacheCache cache = (EhCacheCache) cacheManager.getCache(cacheName);
			StatisticsGateway stat = cache.getNativeCache().getStatistics();
			
			long size = stat.getSize();
			double recentRatio = stat.cacheHitRatio();
			long hit = stat.cacheHitCount();
			long miss = stat.cacheMissCount();
			String totalRatio = "NaN";
			if(hit+miss!=0){
				totalRatio = df.format(hit*100/(hit+miss));
			}			

			logger.info("Cache Info | Cache: {}, size:{}, hit:{}, miss:{}, recent_ratio:{}, total_ratio:{}%", cacheName, size, hit, miss, recentRatio, totalRatio);			
		}
		return "OK";
	}
}
