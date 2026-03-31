package com.mocktest;

import java.util.Scanner;

public class SumOfTwoMethods {
	
	public static void main(String[] args) {
		SumOfTwoMethods s=new SumOfTwoMethods();
		Scanner sc=new Scanner(System.in);		

		System.out.println("Enter First number");
		int num1=sc.nextInt();
		
		System.out.println("Enter Second number");
		int num2=sc.nextInt();
		
		int result=s.add(num1,num2);
		System.out.println("The Addition is:"+result);
		
		
		System.out.println("Enter First Number:");
		int num3=sc.nextInt();
		
		
		System.out.println("Enter Second Number:");
		int num4=sc.nextInt();
		
		int result1=s.add1(num3,num4);
		System.out.println("The Addition is:"+result1);
		
		
		System.out.println("Addition Is :"+(result+result1));
	}
	
	  int add(int num1,int num2) {
		return  num1+num2;
		
	}
  int add1(int num3,int num4) {
		return num3+num4;
		
	}
	
}