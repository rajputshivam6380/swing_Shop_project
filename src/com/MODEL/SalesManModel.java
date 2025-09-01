package com.MODEL;

public class SalesManModel {
	private int id;
	private String name ;
	private int experience;
	private String SalesMan_MobileNumber;
	public SalesManModel(int id, String name, int experience, String salesMan_MobileNumber) {
		super();
		this.id = id;
		this.name = name;
		this.experience = experience;
		SalesMan_MobileNumber = salesMan_MobileNumber;
	}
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
	public int getExperience() {
		return experience;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
	public String getSalesMan_MobileNumber() {
		return SalesMan_MobileNumber;
	}
	public void setSalesMan_MobileNumber(String salesMan_MobileNumber) {
		SalesMan_MobileNumber = salesMan_MobileNumber;
	}
	@Override
	public String toString() {
	    return "\n‍ SALESMAN PROFILE\n" +
	           "-------------------------------\n" +
	           " ID              : " + id + "\n" +
	           " Name            : " + name + "\n" +
	           " Experience      : " + experience + " years\n" +
	           " Mobile Number   : " + SalesMan_MobileNumber + "\n" +
	           "-------------------------------\n";
	}

	
	
	

}
