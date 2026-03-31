package com.operators;

public class ComparisonOp {

	public static void main(String[] args) {
		int i=10;
		int j=10;
		System.out.println(i==j);
		
		System.out.println("*************");
		
		float f1= 10.5f;
		float f2=10.5f;
		System.out.println(f1==f2);
		
		System.out.println("*************");

		
		char c='A';
		char c1=(char)65;
		System.out.println(c==c1);
		System.out.println("*************");

		
		String s="Nithisha";
		String s1="Nithisha";
		System.out.println(s==s1);
		System.out.println("*************");
		
		String s3= new String("Manusha");
		String s4=new String("Manusha");
		System.out.println(s3==s4);
		System.out.println("*************");
		
		System.out.println(s3.equals(s4));
		System.out.println(s3.equalsIgnoreCase(s4));
		System.out.println("*************");
		
		Integer i1=10;
		Integer i2=10;
		System.out.println(i1==i2);
		System.out.println("*************");
		
		
//		integer value is up to 127 after that what will give more than that it will give false.
		Integer i3=200;
		Integer i4=200;
		System.out.println(i3==i4);
		
		

	}

}
