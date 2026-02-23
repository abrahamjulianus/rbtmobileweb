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

import id.co.xl.rbt.model.BuyForm;
import id.co.xl.rbt.model.Config;
import id.co.xl.rbt.model.MenuData;
import id.co.xl.rbt.model.Song;
import id.co.xl.rbt.service.AuthService;
import id.co.xl.rbt.service.BuyService;
import id.co.xl.rbt.service.ConfigService;
import id.co.xl.rbt.service.MenuDataService;
import id.co.xl.rbt.service.SongService;

@Controller
public class BuyController {
	private static final Logger logger = LoggerFactory.getLogger(BuyController.class);
	
	@Autowired	
	ConfigService configService;
	
	@Autowired
	MenuDataService menuDataService;
	
	@Autowired
	SongService songService;	
		
	@Autowired
	BuyService buyService;
		
	@RequestMapping("/buy")
	public String buy(@RequestParam(value="name", required=false, defaultValue="Buy") String name,
			@SessionAttribute(value = AuthService.AUTH_MSISDN, required=false) String c_msisdn,
			@RequestParam(value="token", required=false, defaultValue="") String token,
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
		
		logger.info("controller={} cookie={}",name,c_msisdn);
		 	    	    
		model.addAttribute("c_msisdn", c_msisdn);	
		
		BuyForm formval = new BuyForm();
		formval.setToken(token);
		formval.setMsisdn(c_msisdn);
		formval.setArtist(artist);	
		formval.setTitle(title);
		formval.setMcode(mcode);
		formval.setVcode(vcode);
		formval.setKd_free(kd_free);
		formval.setKd_5k(kd_5k);
		formval.setKd_3k(kd_3k);
		formval.setKd_2k(kd_2k);
		formval.setKd_1k(kd_1k);
		formval.setPurch_type(purch_type);
		
		String messagePurchase = buyService.prosesBuy(formval);
		model.addAttribute("message", messagePurchase);
		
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
		
		/*model.addAttribute("name", name);
		model.addAttribute("token", token);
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
		model.addAttribute("purch_type", purch_type);*/
		
		return "buy";
	}

}