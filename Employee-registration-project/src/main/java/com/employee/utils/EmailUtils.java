package com.employee.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Component
public class EmailUtils {

	@Autowired
	private JavaMailSender mailSender;
	public boolean sendMail(String to,String subject,String body) throws MessagingException
	{
//		SimpleMailMessage mailMessage=new SimpleMailMessage();
//		mailMessage.setTo(to);
//		mailMessage.setSubject(subject);
//		mailMessage.setText(body);
		
		MimeMessage mailMessage=mailSender.createMimeMessage();
		
		MimeMessageHelper helper=new MimeMessageHelper(mailMessage);
		helper.setText(body,true);
		helper.setTo(to);
		helper.setSubject(subject);
		mailSender.send(mailMessage);
		return true;
		
	}
}
