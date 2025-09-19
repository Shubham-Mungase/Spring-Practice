package com.springboot1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class TestController {
	@GetMapping("/hello")
	@ResponseBody
	public String hello()
	{
		return "<h1>Welcome Shubham Its Me SPRING BOOT 😘😘</h1>";
	}

}
