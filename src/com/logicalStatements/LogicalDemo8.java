package com.logicalStatements;

import java.util.Scanner;

public class LogicalDemo8 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
         System.out.println("Enter  First number : ");
         int a=sc.nextInt();
         System.out.println("Enter second number :");
         int b=sc.nextInt();
         if(a>b) {
        	 System.out.println("a is big");
         }else {
        	 System.out.println("b is big");
         }
         sc.close();
	}

}
