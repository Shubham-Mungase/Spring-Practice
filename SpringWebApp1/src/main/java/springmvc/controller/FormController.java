package springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import springmvc.model.Student1;
@Controller
@RequestMapping("/SpringWebApp1")
public class FormController {
	 @GetMapping("/home5")
	    @ResponseBody
	public String home5()
	{
		return "complexform";
	}
	@RequestMapping(path="/register1",method = RequestMethod.POST)
	public String register(@ModelAttribute("student1") Student1 stu)
	{
		System.out.println(stu);
		return "Success";
	}

}
