package com.loopstatements;

import java.util.Scanner;

public class PrintMultiplicationtable {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter A number To proceed :");
		int n=sc.nextInt();
		System.out.println("Enter For Upto End :");
		int n1=sc.nextInt();
		int pro=1;
		for(int i=1;i<=100;i++) {
			pro=n*i;
			System.out.println(n+"X"+i+"="+pro);
		}
	}

}
