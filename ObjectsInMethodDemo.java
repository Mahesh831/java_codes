package com.java.methods;

class Student{
	int rollno = 3;
	double totalMarks = 565.50;
	String name = "Mahesh";
}

public class ObjectsInMethodDemo {

	public static void main(String[] args) {
		
		Student s1 = new Student();
		ObjectsInMethodDemo om = new ObjectsInMethodDemo();
		om.show(s1);

	}
	
	void show(Student s2) {
		System.out.println("Roll No: "+s2.rollno+",Total Marks: "+s2.totalMarks+", Name: "+s2.name);
	}

}
