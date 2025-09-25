package com.wipro.jenkinDemoController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RequestMapping("/jenkinDemo")
@RestController
public class JenkinController {
	@GetMapping
	public String message() {
		return "hello jenkins";
	}

}
