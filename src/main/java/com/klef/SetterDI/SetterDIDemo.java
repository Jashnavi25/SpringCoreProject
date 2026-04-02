package com.klef.SetterDI;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SetterDIDemo
{
	public static void main(String args[])
	{
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationcontext.xml");
		
		Student s = (Student) context.getBean("studentbean"); // at this step, object will be created at run time
		
		System.out.println(s.toString());
		
		context.close();
	}
}