package id.co.xl.rbt.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import id.co.xl.rbt.model.BuyForm;

@Service
public class BuyService {
	private static final Logger logger = LoggerFactory.getLogger(BuyService.class);
	
	@Autowired
	HttpAdapter httpAdapter;
	
	public String prosesBuy(BuyForm valueform){
		logger.info("prosesBuy valueform={}",valueform.toString());
		String returnval = "Success";
		String msgKey;
		
		if(valueform.getPurch_type().equals("") || valueform.getPurch_type().equals("normal")){
			msgKey = valueform.getMcode();
		}else if(valueform.getPurch_type().equals("free")){
			msgKey = valueform.getKd_free();
		}else if(valueform.getPurch_type().equals("free_tier")){
			msgKey = "tr#3000#"+valueform.getKd_free();
		}else if(valueform.getPurch_type().startsWith("discount")){
			String nilaiDiskon = valueform.getPurch_type().substring(8);
			logger.info("prosesBuy nilaiDiskon={}",nilaiDiskon);
			if(nilaiDiskon.equalsIgnoreCase("5k")){
				msgKey = valueform.getKd_5k();
			}else if(nilaiDiskon.equalsIgnoreCase("3k")){
				msgKey = valueform.getKd_3k();
			}else if(nilaiDiskon.equalsIgnoreCase("2k")){
				msgKey = valueform.getKd_2k();
			}else if(nilaiDiskon.equalsIgnoreCase("1k")){
				msgKey = valueform.getKd_1k();
			}else{
				msgKey = valueform.getMcode();
			}
			
		}else{
			msgKey = valueform.getMcode();
		}
		
		logger.info("prosesBuy msgKey={}",msgKey);
		
		int rtnSend = httpAdapter.sendWebHttpRequestwithCh(valueform.getMsisdn(), msgKey, "mobileweb");
		if(rtnSend < 0){
			returnval = "Maaf permintaan belum dapat dilayani";//+rtnSend;
		}else{
			returnval = "SELAMAT! \r\n\r\n RBT yang kamu pilih akan segera aktif setelah mendapatkan SMS konfirmasi dari kami";
		}
		
		return returnval;
	}	
}
