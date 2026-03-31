package com.lmethodsanguagefundamentals;

//no arguments +no return type
//WAP to calculate two numbers and print the same
//with arguments+ no return type

public class MethodsDemo5 {

	static int a, b = 10;

	public static void main(String[] args) {
		System.out.println("main method started!!");

		System.out.println(a);
		System.out.println(b);
// call by value
		greet("good morning", 10);
		addition(100, 200);
		subtraction(200, 100);
	}

	static void greet(String wish, int time) {
		System.out.println("Greeting:" + wish);
		System.out.println("Greeting:" + time);

	}
	
	static void addition(int a,int b) {
	System.out.println(" In Addition :");
	System.out.println(a+b);
		
	}
	
	static void subtraction(float f,double d) {
		System.out.println(" In subtraction :");
		System.out.println(f-d);
			
		}
	
	
	
   }

