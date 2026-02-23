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

import id.co.xl.rbt.model.Song;
import id.co.xl.rbt.service.AuthService;
import id.co.xl.rbt.service.PageWrapper;
import id.co.xl.rbt.service.SongService;

@Controller
public class ListsongController {
	private static final Logger logger = LoggerFactory.getLogger(ListsongController.class);
	
	@Autowired
	SongService songService;
	
	@RequestMapping("/listsong")
	public String listsong(@RequestParam(value="name", required=false, defaultValue="ListSong") String name, 
			@RequestParam(value="hd", required=true) String hd, 
			@SessionAttribute(value = AuthService.AUTH_MSISDN, required=false) String c_msisdn, Model model, Pageable pageable) {
		
		logger.info("controller={} c_msisdn={}",name,c_msisdn);
		    
	    	    
		model.addAttribute("c_msisdn", c_msisdn);	
		
		model.addAttribute("name", name);
		
		//System.out.println("getPageNumber : " + pageable.getPageNumber()+" getPageSize : " + pageable.getPageSize()+"  getSort : " + pageable.getSort());
		try{			
			PageWrapper<Song> page = new PageWrapper<Song> (songService.selectSongPageable(hd, pageable), "/listsong?hd="+hd);
			
			model.addAttribute("page", page);
			model.addAttribute("head", page.getContent().get(0).getHeader());
			model.addAttribute("hd", hd);
			
			return "listsong";
		}catch(Exception e){
			model.addAttribute("status", "Maaf");
			model.addAttribute("message", "Data tidak ditemukan");			
			return "error";
		}
	}

}