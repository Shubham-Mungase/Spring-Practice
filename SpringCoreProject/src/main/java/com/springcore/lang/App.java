package com.springcore.lang;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpressionParser;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/lang/config.xml");
		Demo demo= context.getBean("demo",Demo.class);
		System.out.println(demo);
		SpelExpressionParser ex=new SpelExpressionParser();
		Expression expr=ex.parseExpression("12+24");
		System.out.println(expr.getValue());
	}

}
