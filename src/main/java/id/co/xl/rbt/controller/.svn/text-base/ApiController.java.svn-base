package id.co.xl.rbt.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import id.co.xl.rbt.model.Api;

@RestController
@RequestMapping("/api")
public class ApiController {
	private static final Logger logger = LoggerFactory.getLogger(ApiController.class);
	
	@RequestMapping(value ="/apiJson", produces = "application/json")
	public Api getApiJson(@RequestParam(value="name", required=false, defaultValue="Api") String name,
			@RequestParam(value="msisdn", required=true) String msisdn,
			@RequestParam(value="keyword", required=true) String keyword) {

		logger.info("controller={} msisdn={} keyword ={}", name, msisdn, keyword);
		
		Api respjson = new Api();
		respjson.setName(name);
		respjson.setMsisdn(msisdn);
		respjson.setKeyword(keyword);
		respjson.setStatus("Success");
		return respjson;
	}

}