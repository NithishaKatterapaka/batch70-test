package com.operators;

import java.util.Scanner;

public class TernaryOp {

	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		int max;

		max = (a > b) ? a : b;
		System.out.println("max values is:"+max);
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age");
		int age=sc.nextInt();
		
		boolean isEligible = (age>18)?true:false;
		String isEligible1 = (age>18)?"Yes":"No";
		
		System.out.println("The Enter Age is eligible..?"+isEligible);
		
		int x=10;
		int y=20;
		int z=10;
		int max1=(x>y)?((x>z)?x:z):((y>z)?y:z);
			System.out.println("Max Value is :"+max1);
	

	}

}
