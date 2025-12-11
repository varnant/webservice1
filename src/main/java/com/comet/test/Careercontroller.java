package com.comet.test;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Careercontroller {
	
	@Autowired CareerService careerservice;
	
	@RequestMapping("/GetAllCareers")
	public List<Career> GetAllCareers(){
		return careerservice.getCareers();
	
		
	}

}
