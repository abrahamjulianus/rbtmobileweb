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
public class SearchController {
	private static final Logger logger = LoggerFactory.getLogger(SearchController.class);

	@Autowired
	SongService songService;
	
	@RequestMapping("/search")
	public String search(@RequestParam(value="name", required=false, defaultValue="Search") String name,
			@SessionAttribute(value = AuthService.AUTH_MSISDN, required=false) String c_msisdn, 
			@RequestParam(value="search", required=false, defaultValue="") String search,
			Model model, Pageable pageable) {
		
		logger.info("controller={} c_msisdn={} search ={}", name, c_msisdn, search);
		
		model.addAttribute("c_msisdn", c_msisdn);
		
		model.addAttribute("name", name);
		
		//System.out.println("getPageNumber : " + pageable.getPageNumber()+" getPageSize : " + pageable.getPageSize()+"  getSort : " + pageable.getSort()+" search="+search);
		String searchval = search.toLowerCase();
		try{
			PageWrapper<Song> page = new PageWrapper<Song> (songService.selectSongSearchPageable(searchval, pageable), "/search?search="+search);
			model.addAttribute("page", page);
		
			return "search";
		}catch(Exception e){
			model.addAttribute("status", "Sorry!!");
			model.addAttribute("message", "Data not found");			
			return "error";
		}		
	}

}