package id.co.xl.rbt.config;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.web.util.matcher.IpAddressMatcher;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix="whitelist_msisdn_header")
public class WhitelistIpMsisdnHeaderConfig {
	private List<String> ips = new ArrayList<>();
	
	private List<IpAddressMatcher> ipMatchers = new ArrayList<>();

    public List<String> getIps() {
        return this.ips;
    }

    public void setIps(List<String> ips) {
		this.ips = ips;
	}

	@PostConstruct
    public void init(){
    	for(String ip: ips){
    		IpAddressMatcher ipMatcher = new IpAddressMatcher(ip);
    		ipMatchers.add(ipMatcher);
    	}
    }
    
    @Cacheable("WhiteListIpCache")
    public boolean isIpInWhitelist(String ipToCheck){
    	for(IpAddressMatcher ipMatcher:ipMatchers){
    		if(ipMatcher.matches(ipToCheck)){
    			return true;
    		}
    	}
    	return false;
    }
}
