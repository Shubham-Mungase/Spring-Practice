package com.fileupload.controller;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class MyController {
	
	@RequestMapping(value ="/about",method = RequestMethod.GET)
	public String about(Model model)
	{
		System.out.println("I am in Controller");
		model.addAttribute("name","Shubham");
		model.addAttribute("currentdate",new Date().toLocaleString());
		return "about";
	}
	@GetMapping("/example-loop")
	public String iterateHandeler(Model model)
	{
		List<String> names=List.of("Shubham","Suhani","Vaishnavi","Mahesh","Shravani");
		model.addAttribute("names",names);
		return "exampleloop";
		
	}
	@GetMapping("/condition")
	public String conditionHandler(Model m)
	{
		m.addAttribute("isActive", true);
		m.addAttribute("gender","M");
		List<Integer> list = List.of(232,567,34,12,88);
		m.addAttribute("mylist",list);
		return "condition";
	}
	
	@GetMapping("service")
	public String serviceHandler(Model m)
	{
		m.addAttribute("title","FullStack Developer");
		m.addAttribute("subtitle","web course");
		return "service";
	}
	
	@GetMapping("aboutnew")
	public String aboutnew(Model m)
	{
		m.addAttribute("content","ok");
		return "aboutnew";
	}
	@GetMapping("contactus")
	public String contactus(Model m)
	{
		m.addAttribute("content","ok");
		return "contactus";
	}
	
}
