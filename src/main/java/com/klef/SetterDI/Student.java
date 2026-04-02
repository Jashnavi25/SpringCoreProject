package com.klef.SetterDI;

import java.util.List;

public class Student 
{
	private int id; // primitive data type
	private String name; // non primitive data type
	private String gender; // non primitive data type
	private double age; // primitive data type
	private boolean active; // primitive data type
	private List<String> courses; // non primitive data type
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public double getAge() {
		return age;
	}
	public void setAge(double age) {
		this.age = age;
	}
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active = active;
	}
	public List<String> getCourses() {
		return courses;
	}
	public void setCourses(List<String> courses) {
		this.courses = courses;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", gender=" + gender + ", age=" + age + ", active=" + active
				+ ", courses=" + courses + "]";
	}
}
