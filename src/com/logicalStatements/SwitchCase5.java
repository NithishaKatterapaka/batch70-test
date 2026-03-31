package com.logicalStatements;

import java.util.Scanner;

public class SwitchCase5 {
	
	static String getDayInfo(String day) {
		
		switch(day) {
		case"Monday":
		       return "Lazy day";
		case "Tuesday","Wednesday","Thursday":
			return("Normal Days");
		case"Friday":
			return  "Weekend Mood On";
		case"Saturday","Sunday":
			return" Weekend Holidays";
		}
		return day;
		
	}

	public static void main(String[] args) {
//		System.out.println("Days Info");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a day to provide the days Info");
		String day=sc.next();
		System.out.println(getDayInfo(day));
		
		sc.close();

		}
	
	}


