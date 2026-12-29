package com.flipkart.payment.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("flipkart")
public class FlipkartShopping {
	
	private Payment payment;
	
	@Autowired
	public void setPayment(Payment payment) {
		this.payment=payment;
	}

	
	public void checkout(double amount) {
		String mode=payment.getClass().getSimpleName();
		if(payment instanceof Card) {
			mode += "(" + ((Card)payment).getBankname() +")";
		}else if(payment instanceof NetBanking) {
			mode += "(" + ((NetBanking)payment).getBank() +")";
		}
		if(payment.verifyPayment()) {
			System.out.println("Payment of Rs."+amount+" verified and Successful via "+mode+"!");
		}
		else {
			System.out.println("Payment Verification Failed via "+mode+". please check detaails.");
		}
	}
}
