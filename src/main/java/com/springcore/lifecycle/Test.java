package com.springcore.lifecycle;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// registerShutdownHook is present in AbstractApplicationContext not in ApplicationContext
		// so to use registerShutdownHook we need to use AbstractApplicationContext
		// registerShutdownHook is used to call destroy the bean 
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/lifecycle/lifecycleConfig.xml");
		Samosa  samosa = (Samosa)context.getBean("samosa1");
		System.out.println(samosa);
		// registering Shutdown Hook
		context.registerShutdownHook();
		System.out.println(samosa);
	}

}
