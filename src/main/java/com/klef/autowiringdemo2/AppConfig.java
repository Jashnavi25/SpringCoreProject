package com.klef.autowiringdemo2;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig 
{
	@Bean(name="userbean")
	public User user()
	{
		User u  = new User();
		u.setId(1);
		u.setName("RAM");
		u.setStatus(true);
		u.setSkills(Arrays.asList(new String[] {"CLOUD","FULLSTACK","DEVOPS"}));
		
		return u;
	}
	
	@Bean(name="certificationbean")
	public Certification certification()
	{
		Certification c = new Certification();
		c.setCid(1001);
		c.setCname("AWS CP");
		c.setCost(8000);
		c.setCerticationdate("20/10/2025");
		
		return c;
	}
}
