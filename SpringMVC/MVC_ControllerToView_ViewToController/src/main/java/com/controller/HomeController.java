package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
	@RequestMapping(path="/")
	public String getIndexPage() {
		System.out.println("getIndex method get called");
		return "index";
	}
}
