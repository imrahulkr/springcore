package com.springcore.ref;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/ref/springRefConfig.xml");
		A a =(A)context.getBean("a");
		System.out.println(a);
		
		A a2 =(A)context.getBean("a2");
		System.out.println(a2);
	}

}
