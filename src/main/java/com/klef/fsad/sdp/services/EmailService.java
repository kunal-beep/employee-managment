package com.klef.fsad.sdp.services;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.klef.fsad.sdp.model.Email;
import com.klef.fsad.sdp.repository.EmailRepository;

@Service
public class EmailService {
	
	@Autowired
	private JavaMailSender mailSender;
	@Autowired
	private EmailRepository emailRepository;
	
	public void sendEmail(String to, String subject, String body) {
		Email e=new Email();
		e.setRecipent(to);
		e.setSubject(subject);
		e.setMesssage(body);
		e.setSentAt(LocalDateTime.now());
		
		try {
			SimpleMailMessage message = new SimpleMailMessage();
			message.setTo(to);
			message.setSubject(subject);
			message.setText(body);
			
			mailSender.send(message);
			e.setStatus("SUCCESS");
		}
		
		catch(Exception ex){
			e.setStatus("Failure");
			System.out.println(ex.getMessage());
		}
		emailRepository.save(e);
	}
		
		public void sendResetLink(String toEmail,String resetLink) {
			String subject = "Password Reset Request link";
			String body = "Hello \n\n Click the below link to reset your password:\n"+resetLink+"\n\n If you didnt request this , Please Ignore ";
			sendEmail(toEmail,subject,body); 
			
		}
	}


