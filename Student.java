package com.java.staticvariableandmethod;

public class Student {
	
	int rollno;
	String name;
	static String college = "MVGR"; //static variable
	
	Student(int r, String n){
		rollno=r;
		name=n;
	}

	static void change() { //static method
		college="GOVT";
	}
	
	void display() { //instance method
		System.out.println("Roll Num -> "+rollno+", Name -> "+name+", College Name -> "+college);
	} 
	
	public static void main(String[] args) {
		
		Student.change();//calling static method
		
		Student s = new Student(101,"Thatwik");
		Student s2 = new Student(102,"Sai Teja");
		Student s3 = new Student(103,"Mahesh");
		
		s.display();
		s2.display();
		s3.display();
		
	}

}
