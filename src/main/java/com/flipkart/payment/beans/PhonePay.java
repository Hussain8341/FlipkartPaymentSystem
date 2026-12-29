package com.flipkart.payment.beans;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PhonePay implements Payment{
	private String qrcode;
	private String expected;
	
	@Override
	public boolean verifyPayment() {
		if(qrcode != null && qrcode.contains("#")) {
			String extracted=qrcode.split("#")[1];
			return extracted.equalsIgnoreCase(expected);
			
		}
		
		return false;
	}
	

}
