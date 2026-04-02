package com.klef.ConstructorDI;

import java.util.List;

public class Faculty 
{
	private int id; // primitive data type
	private String name; // non primitive data type
	private String designation; // non primitive data type
	private double salary; // primitive data type
	private boolean active; // primitive data type
	private List<String> certifications; // non primitive data type
	private List<String> courses;  // non primitive data type
	
	public Faculty(int id, String name, String designation, double salary, boolean active, List<String> certifications,
			List<String> courses) 
	{
		super();
		this.id = id;
		this.name = name;
		this.designation = designation;
		this.salary = salary;
		this.active = active;
		this.certifications = certifications;
		this.courses = courses;
	}

	@Override
	public String toString() {
		return "Faculty [id=" + id + ", name=" + name + ", designation=" + designation + ", salary=" + salary
				+ ", active=" + active + ", certifications=" + certifications + ", courses=" + courses + "]";
	}
	
}
