package com.flipkart.payment.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.flipkart.payment.beans.FlipkartShopping;
import com.flipkart.payment.config.AppConfiguration;

public class MainApp {
	public static void main(String[] args) {
		ApplicationContext context=
				new AnnotationConfigApplicationContext(AppConfiguration.class);
		
		FlipkartShopping shopping = context.getBean("flipkart",FlipkartShopping.class);
		
		shopping.checkout(2500);
	}

}
