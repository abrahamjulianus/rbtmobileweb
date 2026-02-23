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
import id.co.xl.rbt.model.Song;
import id.co.xl.rbt.service.AuthService;
import id.co.xl.rbt.service.ConfigService;
import id.co.xl.rbt.service.SongService;

@Controller
public class DiscoverController {
	private static final Logger logger = LoggerFactory.getLogger(DiscoverController.class);
	
	@Autowired	
	ConfigService configService;

	@Autowired
	SongService songService;	
	
	@RequestMapping("/discover")
	public String discover(@RequestParam(value="name", required=false, defaultValue="Discover") String name, 
			@SessionAttribute(value = AuthService.AUTH_MSISDN, required=false) String c_msisdn, Model model) {
		
		logger.info("controller={} c_msisdn={}",name,c_msisdn);
			    
		model.addAttribute("c_msisdn", c_msisdn);	
		
		Config dbconfiggroup1 = configService.getConfigValueWebMobile("webmobile.discover.group1");
		Config dbconfiggroup2 = configService.getConfigValueWebMobile("webmobile.discover.group2");
		Config dbconfiggroup3 = configService.getConfigValueWebMobile("webmobile.discover.group3");
		Config dbconfiggroup4 = configService.getConfigValueWebMobile("webmobile.discover.group4");
		Config dbconfiggroup5 = configService.getConfigValueWebMobile("webmobile.discover.group5");
		
		List<Song> list1 = songService.selectSongGenre(dbconfiggroup1.getValue());
		List<Song> list2 = songService.selectSongGenre(dbconfiggroup2.getValue());
		List<Song> list3 = songService.selectSongGenre(dbconfiggroup3.getValue());
		List<Song> list4 = songService.selectSongGenre(dbconfiggroup4.getValue());
		List<Song> list5 = songService.selectSongGenre(dbconfiggroup5.getValue());
		
		String category1 = songService.selectGenreName(dbconfiggroup1.getValue());
		String category2 = songService.selectGenreName(dbconfiggroup2.getValue());
		String category3 = songService.selectGenreName(dbconfiggroup3.getValue());
		String category4 = songService.selectGenreName(dbconfiggroup4.getValue());
		String category5 = songService.selectGenreName(dbconfiggroup5.getValue());
		
		model.addAttribute("name", name);
		model.addAttribute("head1", category1.toUpperCase());
		model.addAttribute("param1", dbconfiggroup1.getValue());
		model.addAttribute("list1", list1);
		model.addAttribute("head2", category2.toUpperCase());
		model.addAttribute("param2", dbconfiggroup2.getValue());
		model.addAttribute("list2", list2);
		model.addAttribute("head3", category3.toUpperCase());
		model.addAttribute("param3", dbconfiggroup3.getValue());
		model.addAttribute("list3", list3);
		model.addAttribute("head4", category4.toUpperCase());
		model.addAttribute("param4", dbconfiggroup4.getValue());
		model.addAttribute("list4", list4);
		model.addAttribute("head5", category5.toUpperCase());
		model.addAttribute("param5", dbconfiggroup5.getValue());
		model.addAttribute("list5", list5);
		
		return "discover";
	}

}