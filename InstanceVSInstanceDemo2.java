package com.java.instancxe_variable_vs_static_variable;

//accessing from  different class
public class InstanceVSInstanceDemo2 {
	
	void m() {
		InstanceVSInstanceDemo i = new InstanceVSInstanceDemo();
		System.out.println(i.y);
		i.m1();
	}
	


	public static void main(String[] args) {
		InstanceVSInstanceDemo2 i2 = new InstanceVSInstanceDemo2();
		i2.m();

	}

}
