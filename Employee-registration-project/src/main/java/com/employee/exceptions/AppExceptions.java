package com.employee.exceptions;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class AppExceptions {
	
	@ExceptionHandler(exception = Exception.class)
	public String handleException(Exception e,Model model)
	{
		model.addAttribute("msg", e);
		return "exceptionViwe";
	}

}
