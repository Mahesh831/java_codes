package com.java.methods;

class Marks{
	int physics = 89;
	int maths = 85;
	int Electronics = 95;
}

public class ObjectsInMethodDemo2 {
	int sum;
	public static void main(String[] args) {
		
		Marks m1 = new Marks(); //we need to create object here because it is different claass
		ObjectsInMethodDemo2 om = new ObjectsInMethodDemo2();
		int result = om.show(m1);
		
		System.out.println(result);

	}
	
	int show(Marks m2) {//passing class object as parameter in show method
		sum = m2.physics+m2.maths+m2.Electronics;
		return sum;
	}

}
