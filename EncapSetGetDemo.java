package com.java.encapsulation;

public class EncapSetGetDemo {

	private String name;
	
	//retrieving the name
	public String getName() {
		System.out.println("Accessing name");
		return name;
	}
	
	//setting the name
	public void setName(String name) {
		System.out.println("Changing name");
		this.name = name;
	}

}
