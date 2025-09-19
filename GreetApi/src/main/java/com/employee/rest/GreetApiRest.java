package com.employee.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.clients.WelcomeAPI;

@RestController
public class GreetApiRest {
	
	@Autowired
	private Environment environment;
	@Autowired
	private WelcomeAPI api;
	
	@GetMapping("/greet")
	public String greetMsg()
	{
		String welcomemsg = api.invokeWelcomeApi();
		String property = environment.getProperty("server.port");
		String greetmsg="Good Morning ("+property+")";
		return greetmsg+welcomemsg;
	}

}
