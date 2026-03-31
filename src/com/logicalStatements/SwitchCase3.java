package com.logicalStatements;

import java.util.Scanner;

public class SwitchCase3 {

	public static void main(String[] args) {
		System.out.println("Ages Info");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age :");
		int age=sc.nextInt();
		switch(age) {
		case 1:
			if(age<=5) {
				System.out.println("you are kid");
			}
		case 6:
			if(age<=12) {
				System.out.println("you are child");
		}
		case 13:
			if(age<=19) {
				System.out.println("you are Teenage");
		}
		case 20:
			if(age<=35) {
				System.out.println("you are Middile age ");
		}
		case 36 :
			if(age<=59) {
				System.out.println("you are Middile age ");
		}

			default:
				System.out.println("Entered age is Invalid");
				
	}

}
}
