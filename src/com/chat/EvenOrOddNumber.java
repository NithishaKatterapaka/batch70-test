package com.chat;
import java.util.Scanner;
public class EvenOrOddNumber {
	
	 static boolean evenNumber(int number) {
	
		return number%2==0;
	}

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a Number:");
		int  result=sc.nextInt();
		System.out.println(evenNumber(result));
		
	}

}
