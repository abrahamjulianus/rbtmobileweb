package id.co.xl.rbt.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;

import id.co.xl.rbt.model.MenuData;
import id.co.xl.rbt.service.AuthService;
import id.co.xl.rbt.service.MenuDataService;
import id.co.xl.rbt.service.PageWrapper;

@Controller
public class ListmenuController {
	private static final Logger logger = LoggerFactory.getLogger(ListmenuController.class);
	
	@Autowired
	MenuDataService menuDataService; 
		
	@RequestMapping("/listmenu")
	public String listmenu(@RequestParam(value="name", required=false, defaultValue="Listmenu") String name, 
			@RequestParam(value="id", required=true) String id, 
			@SessionAttribute(value = AuthService.AUTH_MSISDN, required=false) String c_msisdn, Model model, Pageable pageable) {
		
		logger.info("controller={} c_msisdn={}",name,c_msisdn);
			    
		model.addAttribute("c_msisdn", c_msisdn);	
		
		if(id.equals("2")){
			model.addAttribute("name", "Gratis");
		}
		
		//System.out.println("getPageNumber : " + pageable.getPageNumber()+" getPageSize : " + pageable.getPageSize()+"  getSort : " + pageable.getSort());
		try{
			PageWrapper<MenuData> page = new PageWrapper<MenuData> (menuDataService.selectListMenuPageable(id, pageable), "/listmenu?id="+id);
	
			model.addAttribute("head", page.getContent().get(0).getHeaderName().toUpperCase());
			model.addAttribute("page", page);
			
			return "listmenu";
		}catch(Exception e){
			model.addAttribute("status", "Sorry!!");
			model.addAttribute("message", "Data not found");			
			return "error";
		}
	}

}