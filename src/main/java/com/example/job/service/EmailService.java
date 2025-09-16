package com.example.job.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

@Configuration
public class EmailService {
   
	@Autowired
	JavaMailSender mailSender;
	
	public void sendOtp(String toEmail,String otp) {
		SimpleMailMessage simpleMessage=new SimpleMailMessage();
	simpleMessage.setTo(toEmail);
	simpleMessage.setSubject("YOUR OTP IS OF JOBPORTAL");
	simpleMessage.setText("YOUR OTP FOR REGISTERATION IS "+otp);
	mailSender.send(simpleMessage);
	
	
	}

}
