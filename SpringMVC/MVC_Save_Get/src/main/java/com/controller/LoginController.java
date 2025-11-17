package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.entity.Login;
import com.service.LoginService;

@Controller
public class LoginController {
	//handler methods
	//autowired service
	@Autowired
	private LoginService loginService;
	
	@RequestMapping(path="/")
	public String getIndexpage() {
		return "index";
	}
	@RequestMapping(path="/login")
	public String getLoginPage() {
		return "login";
	}
	@RequestMapping(path="loginSucess",method = RequestMethod.POST)
	public String successpage(@ModelAttribute Login login,Model model) {
		System.out.println(login);
		
		//data base save 
		this.loginService.saveLoginDetails(login);
		
		//get all login data
		List<Login> listOflogin = this.loginService.getLogincredentials();
		model.addAttribute("logindetails",listOflogin);
		return "sucess";
	}
}
