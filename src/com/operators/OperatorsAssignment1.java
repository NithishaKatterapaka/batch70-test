package com.operators;

public class OperatorsAssignment1 {

	public static void main(String[] args) {
		int result=0;
		double a=5.5;
		System.out.println("Addition  :"+result);
//		result =result +a;//type mismatch cannot convert from double to int
		
		result +=a;
		
		double b=2.9;
//		result=(int) (result-b);//type mis match can not convert from double to int
		result -= b;
		System.out.println("Subtraction  :"+result);
		
		
		double c=4.7;
		result *= c;
		System.out.println("Multiplication  :"+result);
		
		
		double d=3;
		result /=d;
		System.out.println("division or quotient :"+result);
		
		double e=1;
		result %=e;
		System.out.println("Modulus or reminder :"+result);
		
		
		
	}

}
