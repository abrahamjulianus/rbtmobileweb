package id.co.xl.rbt.service;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import id.co.xl.rbt.config.WhitelistIpMsisdnHeaderConfig;
import id.co.xl.rbt.model.session.SignedMsisdnAuth;

import static org.mockito.Mockito.when;

import org.junit.After;
import org.junit.Assert;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AuthServiceTest {
	
	@Test
	public void testValidateNullInput(){
		AuthService authService = new AuthService();
		Assert.assertNull(authService.validateMsisdn(null, null, null));		
		Assert.assertNull(authService.validateMsisdn("127.0.0.1", null, null));
	}
	
	@Test
	public void testValidateHeader(){
		AuthService authService = new AuthService();
		
		WhitelistIpMsisdnHeaderConfig whiteConfig = Mockito.mock(WhitelistIpMsisdnHeaderConfig.class);
		when(whiteConfig.isIpInWhitelist("127.0.0.1")).thenReturn(true);
		
		authService.whitelistIpConfig = whiteConfig;
		
		Assert.assertEquals("6281812345", authService.validateMsisdn("127.0.0.1", "6281812345", null));
		Assert.assertNull(authService.validateMsisdn("127.0.0.2", "6281812345", null));
	}
	
	@Test
	public void testIsAuthValidEmptyAuth(){
		AuthService authService = new AuthService();
		Assert.assertEquals(false, authService.isSignedMsisdnAuthValid(null));//null authentication
		Assert.assertEquals(false, authService.isSignedMsisdnAuthValid(new SignedMsisdnAuth())); //empty msisdn	
	}
	
	@Test
	public void testIsAuthValidExpiredAuth(){
		AuthService authService = new AuthService();
		authService.keyEncodeService = KeyEncodeService.getInstance();
		
		AuthService spiedAuthService = Mockito.spy(authService);
		
		long timestamp = 1496745351L;
		String msisdn = "6281812345";
		String signature = KeyEncodeService.getInstance().getSignature(msisdn, timestamp);
		
		Mockito.doReturn(timestamp+spiedAuthService.authExpiredMillis).when(spiedAuthService).currentTimeMillis();
		
		SignedMsisdnAuth msisdnAuth = new SignedMsisdnAuth();
		msisdnAuth.setMsisdn(msisdn);
		msisdnAuth.setTimestamp(timestamp);
		msisdnAuth.setSign(signature);
		
		Assert.assertEquals(true, KeyEncodeService.getInstance().cekValue(msisdn, String.valueOf(timestamp), signature));
		Assert.assertEquals(false, spiedAuthService.isSignedMsisdnAuthValid(msisdnAuth));
	}
	
	@Test
	public void testIsAuthValidValidAuth(){
		AuthService authService = new AuthService();
		authService.keyEncodeService = KeyEncodeService.getInstance();
		
		AuthService spiedAuthService = Mockito.spy(authService);
		
		long timestamp = 1496745351L;
		String msisdn = "6281812345";
		String signature = KeyEncodeService.getInstance().getSignature(msisdn, timestamp);
		
		//set to return 1 second before expired
		Mockito.doReturn(timestamp+spiedAuthService.authExpiredMillis-1).when(spiedAuthService).currentTimeMillis();
		
		SignedMsisdnAuth msisdnAuth = new SignedMsisdnAuth();
		msisdnAuth.setMsisdn(msisdn);
		msisdnAuth.setTimestamp(timestamp);
		msisdnAuth.setSign(signature);
		
		Assert.assertEquals(true, KeyEncodeService.getInstance().cekValue(msisdn, String.valueOf(timestamp), signature));
		Assert.assertEquals(true, spiedAuthService.isSignedMsisdnAuthValid(msisdnAuth));
	}
	
	@Test
	public void testIsAuthNeedEvictionEmptyAuth(){
		AuthService authService = new AuthService();
		Assert.assertEquals(true, authService.isSignedMsisdnAuthNeedEviction(null, null));//null authentication
		Assert.assertEquals(true, authService.isSignedMsisdnAuthNeedEviction("62818123456", null));//null authentication
		Assert.assertEquals(true, authService.isSignedMsisdnAuthNeedEviction(null, new SignedMsisdnAuth()));//null authentication
	}
		
	@Test
	public void testIsAuthNeedEvictionDiffMsisdn(){
		AuthService authService = new AuthService();

		String msisdn = "62818123456";
		SignedMsisdnAuth msisdnAuth = new SignedMsisdnAuth();
		msisdnAuth.setMsisdn("62818123457");		
		
		Assert.assertEquals(true, authService.isSignedMsisdnAuthNeedEviction(msisdn, msisdnAuth));//null authentication
	}
	
	@Test
	public void testIsAuthNeedEvictionTime(){
		AuthService authService = new AuthService();
		authService.keyEncodeService = KeyEncodeService.getInstance();
		
		AuthService spiedAuthService = Mockito.spy(authService);
		
		long timestamp = 1496745351L;
		String msisdn = "6281812345";
		
		SignedMsisdnAuth msisdnAuth = new SignedMsisdnAuth();
		msisdnAuth.setMsisdn(msisdn);
		msisdnAuth.setTimestamp(timestamp);

		//set to return 1 second before expired
		Mockito.doReturn(timestamp+spiedAuthService.authEvictionMillis-1).when(spiedAuthService).currentTimeMillis();
		Assert.assertEquals(false, spiedAuthService.isSignedMsisdnAuthNeedEviction(msisdn, msisdnAuth));
		
		//set to return expired
		Mockito.doReturn(timestamp+spiedAuthService.authEvictionMillis).when(spiedAuthService).currentTimeMillis();		
		Assert.assertEquals(true, spiedAuthService.isSignedMsisdnAuthNeedEviction(msisdn, msisdnAuth));
	}
	
	@After
	public void reset(){
	}
	
}
