package com.klef.autowiringdemo1;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AutoWiringDemo1 
{
	public static void main(String args[])
	{
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationcontext.xml");
		
		System.out.println("***Autowiring Demo using Setter DI***");
		
		Employee emp = (Employee) context.getBean("empbean");
		Address address = (Address) context.getBean("addressbean");
		
		System.out.println(emp.toString()); // it will display emp & address details
		System.out.println(address.toString()); // it will display address details
		
		context.close();
	}
}
