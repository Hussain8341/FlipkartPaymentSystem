package com.flipkart.payment.beans;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Card implements Payment{
	
	private String bankname;
	private String cardnumber;
	
	@Override
	public boolean verifyPayment() {
		boolean isBankValid=bankname != null  && !bankname.trim().isEmpty();
		boolean isCardNumber=cardnumber != null && cardnumber.matches("\\d{16}");
		return isBankValid && isCardNumber;
	}
	
	public String getBankname() {
		return bankname;
	}

}
