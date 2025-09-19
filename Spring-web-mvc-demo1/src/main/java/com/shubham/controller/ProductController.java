package com.shubham.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.shubham.entity.Product;
import com.shubham.service.ProductService;

@Controller
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	@GetMapping("/product")
	public ModelAndView getForm()
	{
		ModelAndView andView=new ModelAndView();
		andView.setViewName("index");
		andView.addObject("getForm", new Product());
		
		return andView;
	}
	

	@PostMapping("/product")
	public ModelAndView saveForm(Product product)
	{
		ModelAndView andView =new ModelAndView();
		
		 boolean saveProduct = productService.saveProduct(product);
		 if(saveProduct)
		 {
			 andView.addObject("msg","Product is saved successfully");
		 }
		 else
		 {
			 andView.addObject("msg","Product is Not Saved");
		 }
		 andView.setViewName("success");
		 
		 return andView;
		
	}
	
	@GetMapping("/display")
	public ModelAndView showDetails()
	{
		ModelAndView andView=new ModelAndView();
		List<Product> products = productService.getProducts();
		andView.addObject("allProduct", products);
		andView.setViewName("show");
		return andView;
	}

}
