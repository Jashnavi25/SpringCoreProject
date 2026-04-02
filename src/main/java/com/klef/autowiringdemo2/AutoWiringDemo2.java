package com.klef.autowiringdemo2;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AutoWiringDemo2 
{
   public static void main(String args[])
   {
	   AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
	   
	   System.out.println("***Autowiring Demo using Setter DI through App Config & Annotations***");
       
	   User user  =  (User) context.getBean("userbean"); // by bean name
	   
	   System.out.println(user.toString()); // this will print user & certification details
	   
	   Certification certification = (Certification) context.getBean("certificationbean");  // by bean name
	   
	   System.out.println(certification.toString()); // this will print certification details only
	   
	   context.close();
   }
}
