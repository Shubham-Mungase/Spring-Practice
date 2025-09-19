package springmvc.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
@Controller
public class HomeController1 {
	@RequestMapping(path = "/homeview",method=RequestMethod.GET)
	public String homeview(Model model)
	{
		model.addAttribute("name","Shubham");
		model.addAttribute("id",1);
		List<String> student=new ArrayList<String>();
		student.add("Aditi");
		student.add("Abhijit");
		student.add("Dinesh");
		model.addAttribute("student",student);
		System.out.println("This Is Home Url");
		return "homeview";
	}
	@RequestMapping(path = "/help",method=RequestMethod.GET)
	public ModelAndView help()
	{
		ModelAndView modelandView = new ModelAndView();
		System.out.println("help controller");
		modelandView.addObject("name","Shubham is best");
		modelandView.setViewName("help");
		return modelandView;
		
	}

}
