package com.javaintro;

public class TestLiteralDemo3 {

	public static void main(String[] args) {
		float f1 = 100;
		float f2 = 0123;//octal-->int-->float
		float f3 = 0123f;
//		float f4 = 123.5;//invalid: double cannot convert to float
		float f5 = 123.5f;
		float f6 = 0x123;//Hexa-->int-->float
//		float f7 = 0123.5;//type mismatch : cannot convert from double to float
		float f7a = 0123.5f;//Float-->float-->123.5
//		float f8 = 0x123.5f;	//Invalid hex literal number
		float f9 = 0x123f;
		float f10 = 1230.5f;
		
		System.out.println(f1);	
		System.out.println(f2);		
		System.out.println(f3);		
		System.out.println(f5);		
		System.out.println(f6);		
		System.out.println(f7a);	
		System.out.println(f9);
		System.out.println(f10);		
		
		double d1 = 100;
		double d2 = 0123;//octal-->int-->float
		double d3 = 0123f;
		double d4 = 123.5;
		double d5 = 123.5f;
		double d6  = 0x123;//Hexa-->int-->float
		double d7 = 0123.5;//type mismatch : cannot convert from double to float
		double d7a = 0123.5f;//Float-->float-->123.5
//		double d8 = 0x123.5f;	//Invalid hex literal number
		double d9 = 0x123f;
		double d10 = 1230.5f;
		
		System.out.println("");	

		System.out.println(d1);	
		System.out.println(d2);		
		System.out.println(d3);
		System.out.println(d4);
		System.out.println(d5);		
		System.out.println(d6);		
		System.out.println(d7);	
		System.out.println(d7a);	

		System.out.println(d9);
		System.out.println(d10);	
		
	}
	

}
