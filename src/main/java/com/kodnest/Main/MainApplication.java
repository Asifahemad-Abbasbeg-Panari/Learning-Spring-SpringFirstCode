package com.kodnest.Main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MainApplication {

	public static void main(String[] args) {
	ApplicationContext ac	=SpringApplication.run(MainApplication.class, args);
	
			Student s = ac.getBean(Student.class);
			
			System.out.println(s.getId());
			System.out.println(s.getName());
		
		
	}

}
