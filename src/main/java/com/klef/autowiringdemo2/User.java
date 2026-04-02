package com.klef.autowiringdemo2;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

public class User 
{
	private int id;
	private String name;
	private boolean status;
	private List<String> skills;
	@Autowired
	private Certification certification;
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
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public List<String> getSkills() {
		return skills;
	}
	public void setSkills(List<String> skills) {
		this.skills = skills;
	}
	public Certification getCertification() {
		return certification;
	}
	public void setCertification(Certification certification) {
		this.certification = certification;
	}
	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", status=" + status + ", skills=" + skills + ", certification="
				+ certification + "]";
	}
}
