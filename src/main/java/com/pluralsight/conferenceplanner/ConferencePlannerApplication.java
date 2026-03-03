package com.pluralsight.conferenceplanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ConferencePlannerApplication {

	public static void main(String[] args) {
		ApplicationContext ac = SpringApplication.run(ConferencePlannerApplication.class, args);
		for(String beanName : ac.getBeanDefinitionNames()) {
			System.out.println(beanName);
		}
	}

}
