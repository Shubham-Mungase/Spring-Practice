package springmvc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import springmvc.model.User;
import springmvc.service.UserService;

@Controller
public class UserController {
	@Autowired
	private UserService service;
	public void commonDataModel(Model m)
	{
		m.addAttribute("Header1","Shubham Mungase");
		m.addAttribute("Desc","Java Developer");
	}
	@RequestMapping(path="/contact",method = RequestMethod.GET)
	public String showForm(Model m)
	{
		return"contact";
	}
	@RequestMapping(path="/processform",method = RequestMethod.POST)
	public String handleForm(@ModelAttribute User user,Model m)
	{
		System.out.println("User="+user);
		if(user.getUserName().isBlank())
		{
			return"redirect:/contact";
		}
		this.service.createUser(user);
		return "Success";
	}
	

}
