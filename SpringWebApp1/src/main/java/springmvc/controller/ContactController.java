package springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import springmvc.model.User;

@Controller
public class ContactController {
	@RequestMapping(path="/contact",method = RequestMethod.GET)
	public String showForm(Model m)
	{
		m.addAttribute("header1","Shree Genius IT HUB");
		m.addAttribute("Desc","Home Coder");
		return("contact");
	}
	@RequestMapping(path = "/processform",method = RequestMethod.POST)
	public String handleForm(HttpServletRequest request,Model model)
	{
		String email=request.getParameter("email");
		System.out.println("email="+email);
		String user=request.getParameter("userName");
		System.out.println("user="+user);
		model.addAttribute("email",email);
		model.addAttribute("user",user);
		return("Success");
	}
	@RequestMapping(path="/processform1",method = RequestMethod.POST)
	public ModelAndView handleForm1(HttpServletRequest request)
	{
		ModelAndView modelAndView=new ModelAndView();
		User user=new User();
		user.setEmail(request.getParameter("email"));
		user.setUserName(request.getParameter("userName"));
		user.setPassword(request.getParameter("password"));
		modelAndView.addObject("user",user);
		modelAndView.setViewName("Success");
		return(modelAndView);
	}
	
	@RequestMapping(path = "processform2",method = RequestMethod.POST)
	public String handleForm2(@RequestParam("email") String email,@RequestParam("userName") String userName,@RequestParam("password") String password,Model model)
	{
		System.out.println("email="+email);
		User user=new User(email,userName,password);
		model.addAttribute(user);
		return "Success";
	}
	@RequestMapping(path = "processform3",method = RequestMethod.POST)
	public String handleForm3(@RequestAttribute User user,Model model)
	{
		System.out.println(user);
		model.addAttribute("user",user);
		return "Success";
	}
	 
	
	

}
