package com.flipkart.payment.beans;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NetBanking implements Payment{
	
	private String bank;
	private String userId;
	private String password;
	
	@Override
	public boolean verifyPayment() {
		return bank!=null && !bank.trim().isEmpty()
				&& userId!=null && userId.length()>=5
				&& password!=null && password.length()>=6;
	}
	
	public String getBank() {
		return bank;
	}

}
