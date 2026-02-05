package com.java.objectClonning;

public class ObjCloningDemo implements Cloneable {//cloneable interface should be used 
	
	int rollNo;
	String name;
	
	ObjCloningDemo(int rollNo, String name){
		this.rollNo=rollNo;
		this.name=name;
	}
	
	public Object clone() throws CloneNotSupportedException {//clone method should be public modifier
		return super.clone();//super is used because this is from Cloneable interface(Parent class)
	}
	
	public static void main(String[] args) {
		
		try {
			
//			//shallow cloning, here after giving name as Naresh it will not update in output
//			ObjCloningDemo obj1 = new ObjCloningDemo(33,"Mahesh");
//			ObjCloningDemo obj2 = obj1;
//			obj2.name = "Naresh";
			
//			//to overcome above issue we use Deep cloning
//			ObjCloningDemo obj1 = new ObjCloningDemo(33,"Mahesh");
//			ObjCloningDemo obj2 = new ObjCloningDemo(obj1.rollNo, obj1.name);
//			obj2.name = "Naresh";
			
			//deep cloning works correctly but if we have more variables then it will be again problem
			//to overcome that we use "Object Cloning".
			ObjCloningDemo obj1 = new ObjCloningDemo(100,"Mahesh");
			ObjCloningDemo obj2 = (ObjCloningDemo) obj1.clone();
			obj2.rollNo=101;
			
			System.out.println("Std1 - rollNo: "+obj1.rollNo+", Name: "+obj1.name);
			System.out.println("Std2 - rollNo: "+obj2.rollNo+", Name: "+obj2.name);		}
		catch(CloneNotSupportedException e) {
			e.printStackTrace();
		}

	}

}
