package com.logicalStatements;

import java.util.Scanner;

public class SwitchCase9 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
//		Scanner grade=new Scanner(System.in);
		System.out.println("Enter your marks percentage :");
				  
		int mrksp = sc.nextInt();
		String result = switch (mrksp/10) {
		case 10, 9 -> {
			yield "Excellent";
		}
		case 8 -> {
			yield "Very Good";
		}
		case 7 -> {
			yield "Good";
		}
		case 6 -> {
			yield "Just passed";
		}
		case 5 -> {
			yield "Fail";
		}
		default -> {
            yield "Invalid Marks";
        }
		
		};
		System.out.println("Result  :" + result);
		sc.close();
	}

};
