package com.logicalStatements;

import java.util.Scanner;

public class SwitchCase4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a= sc.nextInt();
		System.out.println("Enter b number");
		int b=sc.nextInt();
		System.out.println("Enter a Symbol to proceed the calculation");
		String sym=sc.next();
		
		switch(sym) {
		case "+"->System.out.println(a+b);
		case"-"->System.out.println(a-b);
		case"*"->System.out.println(a*b);
		case"/"->System.out.println(a/b);
		case"%"->System.out.println(a%b);
		default->System.out.println("Entered symbol is invalid to proceed");
		
			
		}
		sc.close();
	}

}
