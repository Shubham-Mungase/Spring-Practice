package springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import springmvc.model.Student2;

@Controller
public class FormController1 {
	@RequestMapping("/home6")
	public String home5()
	{
		return "complexform1";
	}
	@RequestMapping(path="/register1",method = RequestMethod.POST)
	public String register(@ModelAttribute("student1") Student2 stu)
	{
		System.out.println(stu.getAddress());
		return "Success";
	}


}
