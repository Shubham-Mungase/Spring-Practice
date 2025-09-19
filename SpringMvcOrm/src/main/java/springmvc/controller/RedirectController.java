package springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.view.RedirectView;
@Controller
public class RedirectController {
//	@RequestMapping("/one")
//	public String One()
//	{
//		System.out.println("This is One Handler");
//		return "redirect:two";
//	}
	
	@RequestMapping("/one")
	public RedirectView One()
	{
		RedirectView redirectView=new RedirectView();
		redirectView.setUrl("two");
		System.out.println("This is One Handler");
		return redirectView;
	}
	@RequestMapping("/two")
	public String Two()
	{
		System.out.println("This is two Handler");
		return "contact";
	}
}
