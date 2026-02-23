package id.co.xl.rbt.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;

import id.co.xl.rbt.mybatis.mapper.RBTContentMapper;
import id.co.xl.rbt.service.AuthService;

@Controller
public class TokenController {
	private static final Logger logger = LoggerFactory.getLogger(TokenController.class);
	
	@Autowired
	@Qualifier("dsCrbt")
    RBTContentMapper rbtContentMapper; 
		
	@RequestMapping("/token")
	public String subs(@RequestParam(value="name", required=false, defaultValue="Token") String name,
			@SessionAttribute(value = AuthService.AUTH_MSISDN, required=false) String c_msisdn, 
			@RequestParam(value="msisdn", required=false, defaultValue="") String msisdn,
			@RequestParam(value="detailname", required=false, defaultValue="") String detailname,
			@RequestParam(value="artist", required=false, defaultValue="") String artist,
			@RequestParam(value="title", required=false, defaultValue="") String title,
			@RequestParam(value="artist_short", required=false, defaultValue="") String artist_short,
			@RequestParam(value="title_short", required=false, defaultValue="") String title_short,
			@RequestParam(value="mcode", required=false, defaultValue="") String mcode,
			@RequestParam(value="vcode", required=false, defaultValue="") String vcode,
			@RequestParam(value="songimg", required=false, defaultValue="") String songimg,
			@RequestParam(value="songsound", required=false, defaultValue="") String songsound,			
			@RequestParam(value="kd_free", required=false, defaultValue="") String kd_free,
			@RequestParam(value="kd_5k", required=false, defaultValue="") String kd_5k,
			@RequestParam(value="kd_3k", required=false, defaultValue="") String kd_3k,
			@RequestParam(value="kd_2k", required=false, defaultValue="") String kd_2k,
			@RequestParam(value="kd_1k", required=false, defaultValue="") String kd_1k,
			@RequestParam(value="purch_type", required=false, defaultValue="normal") String purch_type,
			Model model) {
		
		logger.info("controller={} c_msisdn={}",name,c_msisdn);
			    	    
		model.addAttribute("c_msisdn", c_msisdn);
		
		model.addAttribute("name", name);
		model.addAttribute("msisdn", msisdn);
		model.addAttribute("detailname", detailname);
		model.addAttribute("artist", artist);
		model.addAttribute("title", title);
		model.addAttribute("artist_short", artist_short);
		model.addAttribute("title_short", title_short);
		model.addAttribute("mcode", mcode);
		model.addAttribute("vcode", vcode);
		model.addAttribute("songimg", songimg);
		model.addAttribute("songsound", songsound);
		model.addAttribute("kd_free", kd_free);
		model.addAttribute("kd_5k", kd_5k);
		model.addAttribute("kd_3k", kd_3k);
		model.addAttribute("kd_2k", kd_2k);
		model.addAttribute("kd_1k", kd_1k);
		model.addAttribute("purch_type", purch_type);
		
		return "token";
	}

}