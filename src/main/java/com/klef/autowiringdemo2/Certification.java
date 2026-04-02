package com.klef.autowiringdemo2;

public class Certification 
{
	private long cid; // certification id
	private String cname; // certification name
	private double cost; // certification cost
	private String certicationdate; // date of completion
	
	public long getCid() {
		return cid;
	}
	public void setCid(long cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public double getCost() {
		return cost;
	}
	public void setCost(double cost) {
		this.cost = cost;
	}
	public String getCerticationdate() {
		return certicationdate;
	}
	public void setCerticationdate(String certicationdate) {
		this.certicationdate = certicationdate;
	}
	@Override
	public String toString() {
		return "Certification [cid=" + cid + ", cname=" + cname + ", cost=" + cost + ", certicationdate="
				+ certicationdate + "]";
	}
}
