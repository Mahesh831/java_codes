package com.java.inheritance;

class Employeer{
	float salary = 30362;
}

public class SingleLevel extends Employeer {
	float bonus = 3062;
	
	public static void main(String[] args) {
		
		SingleLevel sl = new SingleLevel();//have to create object of child class for accessing
		System.out.println("Total income:" +(sl.salary+sl.bonus));

	}

}
