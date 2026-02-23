package id.co.xl.rbt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;

import id.co.xl.rbt.model.Config;
import id.co.xl.rbt.model.MenuData;
import id.co.xl.rbt.model.Song;
import id.co.xl.rbt.service.AuthService;
import id.co.xl.rbt.service.ConfigService;
import id.co.xl.rbt.service.MenuDataService;
import id.co.xl.rbt.service.SongService;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

@Controller
public class HomeController {
	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);
	
	@Autowired	
	ConfigService configService;
	
	@Autowired
	MenuDataService menuDataService;
	
	@Autowired
	SongService songService;
		
	@RequestMapping("/")
	public String home(@RequestParam(value="name", required=false, defaultValue="Home") String name, 
			@SessionAttribute(value = AuthService.AUTH_MSISDN, required=false) String c_msisdn, Model model) {
		
		logger.debug("msisdn from attribute = {}", c_msisdn);
		
		model.addAttribute("c_msisdn", c_msisdn);				
		
		model.addAttribute("name", name);		
		
		Config dbconfigcarousel = configService.getConfigValueWebMobile("webmobile.home.carousel.id");
		Config dbconfigec = configService.getConfigValueWebMobile("webmobile.home.ec.id");
		Config dbgroup1 = configService.getConfigValueWebMobile("webmobile.home.group1");
		
		List<MenuData> listcarousel = menuDataService.getMenuDetail(dbconfigcarousel.getValue());
		List<MenuData> listec = menuDataService.getMenuDetail(dbconfigec.getValue());
		List<MenuData> listgroup1 = menuDataService.getMenuDetail(dbgroup1.getValue());
		
		//List<Song> listgroup1 = songService.selectSongGenre(dbgroup1.getValue());
		//String headgroup1 = songService.selectGenreName(dbgroup1.getValue());
		
		List<Song> topchart = songService.selectTopChart();
		List<Song> newchart = songService.selectNewChart();		
		model.addAttribute("topchart", topchart);
		model.addAttribute("newchart", newchart);
		
		model.addAttribute("listcarousel", listcarousel);
		model.addAttribute("listec", listec);
		model.addAttribute("listgroup1", listgroup1);
		
		model.addAttribute("ecHeader", listec.get(0).getHeaderName());
		model.addAttribute("group1Header", listgroup1.get(0).getHeaderName());
		
		model.addAttribute("idgroup1", dbgroup1.getValue());
		
				
		return "home";
	}
}