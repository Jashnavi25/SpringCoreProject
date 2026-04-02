package com.klef.ConstructorDI;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ConstructorDIDemo
{
	public static void main(String args[])
	{
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationcontext.xml");
		
		Faculty f = (Faculty) context.getBean("facultybean"); // at this step, object will be created at run time
		
		System.out.println(f.toString());
		
		context.close();
	}
}
