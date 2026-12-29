package com.flipkart.payment.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import org.springframework.core.env.Environment;

import com.flipkart.payment.beans.Card;
import com.flipkart.payment.beans.GPay;
import com.flipkart.payment.beans.NetBanking;
import com.flipkart.payment.beans.Paytm;
import com.flipkart.payment.beans.PhonePay;

@Configuration
@ComponentScan(basePackages="com.flipkart.payment.beans")
@PropertySources({
	@PropertySource("classpath:com/flipkart/payment/beans/phonepay.properties"),
	@PropertySource("classpath:com/flipkart/payment/beans/gpay.properties"),
	@PropertySource("classpath:com/flipkart/payment/beans/paytm.properties"),
	@PropertySource("classpath:com/flipkart/payment/beans/hdfccard.properties"),
	@PropertySource("classpath:com/flipkart/payment/beans/sbicard.properties"),
	@PropertySource("classpath:com/flipkart/payment/beans/netbanking.properties")
})
public class AppConfiguration {

	@Autowired
	private Environment environment;
	
	 
	
	@Bean
	public 	PhonePay phonepay() {
		PhonePay phonepay=new PhonePay();
		phonepay.setQrcode(environment.getProperty("qrcode"));
		phonepay.setExpected(environment.getProperty("expected"));
			
		return phonepay;
	}

	@Bean
	public GPay gpay() {
		GPay gpay=new GPay();
		gpay.setQrcode(environment.getProperty("qrcode"));
		gpay.setExpected(environment.getProperty("expected"));
		
		return gpay;
	}
	
	@Bean
	public Paytm paytm() {
		Paytm paytm=new Paytm();
		paytm.setQrcode(environment.getProperty("qrcode"));
		paytm.setExpected(environment.getProperty("expected"));
		
		return paytm;
		
	}
	
	@Bean
	@Primary
	public Card hdfccard() {
		Card hdfccard=new Card();
		hdfccard.setBankname(environment.getProperty("HDFCbankname"));
		hdfccard.setCardnumber(environment.getProperty("HDFCcardnumber"));
		return hdfccard;
	}
	
	@Bean
	public Card sbicard() {
		Card sbicard=new Card();
		sbicard.setBankname(environment.getProperty("SBIbankname"));
		sbicard.setCardnumber(environment.getProperty("SBIcardnumber"));
		
		return sbicard;
	}
	
	@Bean
	public NetBanking netBanking() {
		NetBanking netBanking=new NetBanking();
		netBanking.setBank(environment.getProperty("bank"));
		netBanking.setUserId(environment.getProperty("userId"));
		netBanking.setPassword(environment.getProperty("password"));
		
		return netBanking;
		
	}
	
}
