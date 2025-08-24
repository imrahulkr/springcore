package com.springcore.constructorinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/constructorinjection/constructorConfig.xml");
		Person person  = (Person)context.getBean("person1");
		System.out.println(person);
		Person person2 = (Person)context.getBean("person2");
		System.out.println(person2);
		
		//
		Addition add1 = (Addition)context.getBean("add1");
		add1.doSum();
		Addition add2 = (Addition)context.getBean("add2");
		add2.doSum();
		Addition add3 = (Addition)context.getBean("add3");
		add3.doSum();

	}

}
