package id.co.xl.rbt.config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import org.junit.Assert;

@RunWith(SpringRunner.class)
@SpringBootTest
public class WhitelistIpMsisdnHeaderConfigTest {
		
	@Test
	public void testIpMatch(){
		List<String> ips = new ArrayList<>(Arrays.asList("112.215.63.0/24","112.215.36.0/24"));
		WhitelistIpMsisdnHeaderConfig ipMatcher = new WhitelistIpMsisdnHeaderConfig();
		ipMatcher.setIps(ips);
		ipMatcher.init();
		
		Assert.assertEquals(true, ipMatcher.isIpInWhitelist("112.215.63.27"));
	}
	
	@Test
	public void testIpNotMatch(){
		List<String> ips = new ArrayList<>(Arrays.asList("112.215.63.0/24","112.215.36.0/24"));
		WhitelistIpMsisdnHeaderConfig ipMatcher = new WhitelistIpMsisdnHeaderConfig();
		ipMatcher.setIps(ips);
		ipMatcher.init();
		
		Assert.assertEquals(false, ipMatcher.isIpInWhitelist("112.215.64.27"));
	}
}
