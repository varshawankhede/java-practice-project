package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

	//Request Handler methods
	
	@RequestMapping(path="/")
	public String getIndexPage(Model model) {
		model.addAttribute("name","Smriti mandana");
		model.addAttribute("pincode", 441501);
		model.addAttribute("StudentData",new Student(101,"varsha"));
		return"index";
	}
	
	
	
//	@RequestMapping(path="/login")
//	public String getLoginPage() {
//		return "login";
//	}
}
