package springmvc.controller;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class MyExceptionHandler {
	
	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(NullPointerException.class)
	public String homeExp()
	{
		String str="3 4";
		int a=Integer.parseInt(str);
		System.out.println("a="+a);
		System.out.println("Length="+str.length());
		return "home";
	}
//	@org.springframework.web.bind.annotation.ExceptionHandler({NullPointerException.class,NumberFormatException.class})
//	public String nullException()
//	{
//		return "null_page";
//	}
	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
	@org.springframework.web.bind.annotation.ExceptionHandler(NullPointerException.class)
	public String nullException(Model m)
	{
		m.addAttribute("error", "Null value occurs");
		return "null_page";
	}
	@ExceptionHandler(NumberFormatException.class)
	public String numberException(Model m)
	{
		m.addAttribute("error","Number Format Exception");
		return "null_page";
	}
	@org.springframework.web.bind.annotation.ExceptionHandler(Exception.class)
	public String genericException(Model m)
	{
		m.addAttribute("error","error occurs");
		return "null_page";
	}
	

}
