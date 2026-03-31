package com.loopstatements;

import java.util.Scanner;

public class PrintoddNumbers {
	
	static void  findOdd(int n){
		for(int i=1;i<=n;i++) {
			if(i%2==1) {
				System.out.println(i);
			}
		}
	}

	public static void main(String[] args) {
		System.out.println("Odd numbers");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		findOdd( n);
	}

}
