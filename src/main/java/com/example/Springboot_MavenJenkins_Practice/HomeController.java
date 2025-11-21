package com.example.Springboot_MavenJenkins_Practice;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	
	@RequestMapping("/maven")
	public String webhook() {
		return "Hello Maven Practice";
	}

}