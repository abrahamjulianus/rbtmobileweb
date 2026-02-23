package id.co.xl.rbt.service;

import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class KeyEncodeService {		
    private static final Logger logger = LoggerFactory.getLogger(KeyEncodeService.class);
    private static final char hexDigit[] = {'0', '1', '2', '3', '4', '5', '6', '7','8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    private static KeyEncodeService instance = null;
    private Mac hmac;
    
    /*@Autowired	
	ConfigService configService;
    private Config getsecretKey = configService.getConfigValueFromChannelAll("web.www.keyencode.secretkey");
    */
    private String secretKey = "mobilewebRNI";//getsecretKey.getValue();
        
    public KeyEncodeService(){
    	//logger.info("secretKey ["+secretKey+"]");
    	
        try {
            hmac = Mac.getInstance("HmacSHA1");
            SecretKeySpec secret_key = new SecretKeySpec(secretKey.getBytes(), "HmacSHA1");
            hmac.init(secret_key);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();  //To change body of catch statement use File | Settings | File Templates.
        } catch (InvalidKeyException e) {
            e.printStackTrace();  //To change body of catch statement use File | Settings | File Templates.
        }
    }

    public static KeyEncodeService getInstance(){
		if (instance == null) {
            synchronized (KeyEncodeService.class) {
                if (instance == null) {
                    instance = new KeyEncodeService();
                }
            }
        }
        return instance;
	}

    public String getValue(String signedValue){
        //logger.info("getValue KeyEncode signedValue["+signedValue+"]");

		if(signedValue == null){
			return null;
		}
		String[] token = signedValue.split("\\|");
		if(token.length < 2){
			return null;
		}
		try {
			String signature = getSignature(token[0], token[1]);
            //logger.info("getValue KeyEncode signature["+signature+"]");
			return signature;

		} catch (NumberFormatException e) {
			// TO.DO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}

    public boolean cekValue(String msisdn, String timestamp, String signature){
    	if(msisdn == null || timestamp==null||signature==null){
    		return false;
    	}
    	if(signature.equals(getSignature(msisdn, timestamp))){
            return true;
        }else{
            return false;
        }
    }
    public boolean cekValue(String signedValue){
        //logger.info("cekValue KeyEncode signedValue["+signedValue+"]");

		if(signedValue == null){
            logger.info("cekValue KeyEncode signedValue null["+signedValue+"]");
			return false;
		}
		String[] token = signedValue.split("\\|");

        //logger.info("cekValue token length["+token.length+"]");
        //logger.info("cekValue token 1["+token[0]+"]");
        //logger.info("cekValue token 2["+token[1]+"]");
        //logger.info("cekValue token 3["+token[2]+"]");


		if(token.length < 3){
            logger.info("cekValue KeyEncode token.length["+token.length+"]");
			return false;
		}
		try {
            //String tokenKey = token[2];
			//String signature = getSignature(token[0], token[1]);
            //logger.info("cekValue KeyEncode signature["+signature+"]");

			return cekValue(token[0],token[1],token[2]);

		} catch (NumberFormatException e) {
			// TO.DO Auto-generated catch block
            logger.info("cekValue KeyEncode NumberFormatException["+e+"]");
			e.printStackTrace();
			return false;
		}
	}

    public String getSignature(String text, long timestamp){
		return getSignature(text, String.valueOf(timestamp));
	}
    
    public String getSignature(String text, String timestamp){
		String tobeSigned = text+"|"+timestamp;
		String signedText = "";
		try {
			signedText = bytesToHex(hmac.doFinal(tobeSigned.getBytes("UTF-8")));
		} catch (IllegalStateException e) {
			logger.error(e.getMessage());
		} catch (UnsupportedEncodingException e) {
			logger.error(e.getMessage());
		}

		return signedText;
	}

    private static String bytesToHex(byte[] b) {        
        StringBuilder buf = new StringBuilder();
        for (int j=0; j<b.length; j++) {
            buf.append(hexDigit[(b[j] >> 4) & 0x0f]);
            buf.append(hexDigit[b[j] & 0x0f]);
        }
        return buf.toString();
    }
}