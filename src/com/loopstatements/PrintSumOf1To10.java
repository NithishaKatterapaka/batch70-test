package com.loopstatements;

import java.util.Scanner;

public class PrintSumOf1To10 {
	static void sumNumbers(int num) {
		int sum=0;
		for(int i=1;i<=num;i++) {
			sum=sum+i;
			System.out.println(i);
			System.out.println(sum);
			
		}
	}

	public static void main(String[] args) {
		System.out.println("Sum of 1 to 10 Numbers");
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		sumNumbers(num);

	}

}
