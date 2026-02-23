package id.co.xl.rbt.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;

import id.co.xl.rbt.model.Config;
import id.co.xl.rbt.model.MenuData;
import id.co.xl.rbt.service.AuthService;
import id.co.xl.rbt.service.ConfigService;
import id.co.xl.rbt.service.MenuDataService;

@Controller
public class FaqController {
	private static final Logger logger = LoggerFactory.getLogger(FaqController.class);
	
	@Autowired	
	ConfigService configService;
	
	@Autowired
	MenuDataService menuDataService;
	
	@RequestMapping("/faq")
	public String faq(@RequestParam(value="name", required=false, defaultValue="FAQ") String name,
			@SessionAttribute(value = AuthService.AUTH_MSISDN, required=false) String c_msisdn, Model model) {
		
		logger.info("controller={} c_msisdn={}",name,c_msisdn);
				  
		model.addAttribute("c_msisdn", c_msisdn);
		
		model.addAttribute("name", name);
		model.addAttribute("head", name.toUpperCase());
		
		Config dbconfigFAQ = configService.getConfigValueWebMobile("webmobile.faq.id");
		List<MenuData> listFAQ = menuDataService.getMenuFAQ(dbconfigFAQ.getValue());
		
		model.addAttribute("defaulttab", "content_0");
		model.addAttribute("defaultpath", listFAQ.get(0).getDetailDesc());
		model.addAttribute("listFAQ", listFAQ);
		return "faq";
	}

}