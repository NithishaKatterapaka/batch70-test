package com.loopstatements;

import java.util.Scanner;

public class PrimeNumbers {

	public static void main(String[] args) {
		System.out.println("Prime NUmbers");
		Scanner sc=new Scanner(System.in);
		System.out.println("Eneter A number");
		int n=sc.nextInt();
		int count=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				
				System.out.println("Factorial Numbers");
				System.out.println(n);
				count++;
				System.out.println(count);
			}
		}
        if(count==2) {
        	 System.out.println("Entered number is prime number");
        	 
        }else {
        	System.out.println("Entered number is a non prime number");
        }
	}

}
