package net.learningkafka.emailservice.service;


import lombok.extern.slf4j.Slf4j;
import net.learningkafka.basedomain.dto.OrderEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EmailService {
	
	@Autowired
	private JavaMailSender javaMailSender;
	
	public void createEmail(OrderEvent order){
		String subject = "Order Confirmation";
		
		String body = "Dear Customer,\n\n"
				+ "Your order has been placed successfully.\n\n"
				+ "Order Details:\n"
				+ "Product Name: " + order.getOrder().getName() + "\n"
				+ "Quantity: " + order.getOrder().getQty() + "\n"
				+ "Total Price: ₹" + order.getOrder().getTotalPrice() + "\n\n"
				+ "Thank you for shopping with us!\n\n"
				+ "Best regards,\n";
		sendEmail(order.getOrder().getEmail(),subject,body);
	}
	
	public void sendEmail(String to,String subject,String body){
		try{
			SimpleMailMessage mail=new SimpleMailMessage();
			mail.setTo(to);
			mail.setSubject(subject);
			mail.setText(body);
			javaMailSender.send(mail);
			
		}
		catch (Exception e){
			log.error("Exception while sendEmail",e);
		}
		
	}
	
}
