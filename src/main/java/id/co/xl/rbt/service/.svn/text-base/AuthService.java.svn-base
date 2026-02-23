package id.co.xl.rbt.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import id.co.xl.rbt.config.WhitelistIpMsisdnHeaderConfig;
import id.co.xl.rbt.model.session.SignedMsisdnAuth;

@Service
public class AuthService {
	private static final Logger logger = LoggerFactory.getLogger(AuthService.class);
	
	public static final String AUTH_MSISDN = "_AUTH_MSISDN_";
	
	public static final long DEFAULT_AUTH_EVICTION_MILLIS = 3600000; //1 hour
	public static final long DEFAULT_AUTH_EXPIRED_MILLIS = 86400000; //1 day
	
	@Autowired WhitelistIpMsisdnHeaderConfig whitelistIpConfig;
	@Autowired KeyEncodeService keyEncodeService;
	
	public long authEvictionMillis = DEFAULT_AUTH_EVICTION_MILLIS;
	public long authExpiredMillis = DEFAULT_AUTH_EXPIRED_MILLIS;
	
		
	public String validateMsisdn(String ip, String msisdnHeader, SignedMsisdnAuth signedMsisdnAuth){
		String msisdn = null;
		if(!StringUtils.isEmpty(msisdnHeader)){
			if(whitelistIpConfig.isIpInWhitelist(ip)){
				msisdn = msisdnHeader;
			}
		}else{
			if (isSignedMsisdnAuthValid(signedMsisdnAuth)){
				msisdn = signedMsisdnAuth.getMsisdn();
			}
		}
		logger.debug("validate ip:{} header:{} cookie:{} with result {}", ip, msisdnHeader, signedMsisdnAuth, msisdn);
		return msisdn;
	}
	
	public SignedMsisdnAuth signMsisdn(String msisdn){
		if(StringUtils.isEmpty(msisdn)){
			return null;
		}
		
		SignedMsisdnAuth auth = new SignedMsisdnAuth();
		auth.setMsisdn(msisdn);
		auth.setTimestamp(System.currentTimeMillis());		
		
		signMsisdn(auth);
		
		return auth;
	}
	
	private void signMsisdn(SignedMsisdnAuth auth){
		auth.setSign(keyEncodeService.getSignature(auth.getMsisdn(),auth.getTimestamp()));
	}
	
	protected boolean isSignedMsisdnAuthValid(SignedMsisdnAuth signedMsisdnAuth){
		if(signedMsisdnAuth == null || StringUtils.isEmpty(signedMsisdnAuth.getMsisdn())){
			return false;
		}
		if(keyEncodeService.cekValue(signedMsisdnAuth.getMsisdn(),
				String.valueOf(signedMsisdnAuth.getTimestamp()),signedMsisdnAuth.getSign())){
			if(currentTimeMillis() - signedMsisdnAuth.getTimestamp() < authExpiredMillis){
				return true;
			}			
		}
		return false;
	}

	/**
	 * Check if signed authentication needs to be evicted and replaced with new authentication 
	 * 
	 * @param validatedMsisdn
	 * @param signedMsisdnAuth
	 * @return
	 */
	public boolean isSignedMsisdnAuthNeedEviction(String validatedMsisdn, SignedMsisdnAuth signedMsisdnAuth) {
		//logger.debug("isSignedMsisdnAuthNeedEviction {}, {}",validatedMsisdn, signedMsisdnAuth);
		if(signedMsisdnAuth==null || validatedMsisdn==null){
			return true;
		}
		if(validatedMsisdn.equals(signedMsisdnAuth.getMsisdn())){
			if(currentTimeMillis() - signedMsisdnAuth.getTimestamp() < authEvictionMillis){
				return false;
			}
		}
		return true;
	}
	
	protected long currentTimeMillis(){
		return System.currentTimeMillis();
	}
}
