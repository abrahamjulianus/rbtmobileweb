package id.co.xl.rbt.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import id.co.xl.rbt.model.Config;
import id.co.xl.rbt.mybatis.mapper.RbtuserMapper;
//import id.co.xl.rbt.model.Song;
//import id.co.xl.rbt.mybatis.mapper.RBTContentMapper;

@Controller
public class WelcomeController {

	// inject via application.properties
	@Value("${welcome.message:test}")
	private String message = "Hello World";
	
	@Autowired
	RbtuserMapper rbtuserMapper;

	@RequestMapping("/welcome")
	public String welcome(Map<String, Object> model) {
		List<Config> songs = rbtuserMapper.selectSampleAllConfig();
		model.put("message", this.message);
		model.put("listofcontent", songs.size());
		return "welcome";
	}

}