package com.java.concepts;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Calendar;
import java.util.Date;
//import java.sql.Date;

public class DateTimeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//4 ways to get date and time
		
		//1st
		LocalDate ld = LocalDate.now();
		LocalTime lt = LocalTime.now();
		
		System.out.println(ld);
		System.out.println(lt);
		
		//2nd and 3rd will be same only packages will be different
		Date d = new Date();
		System.out.println("By using Date" +d);
		System.out.println("By using SQL" +d);
		
		//4th Calendar
		Calendar cal = Calendar.getInstance();
		
		System.out.println(cal);
		//if we want only date and time
		System.out.println(cal.getTime());
		

	}

}
