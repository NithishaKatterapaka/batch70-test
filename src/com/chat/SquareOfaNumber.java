package com.chat;

import java.util.Scanner;
public class SquareOfaNumber {
	
	static  int findSquare(int s) {
		return s*s;
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter a number:");
		int sqr=sc.nextInt();
		System.out.println(sqr);
        System.out.println("The Square of a number is:"+findSquare(sqr));
	}

}
