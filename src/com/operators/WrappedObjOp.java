package com.operators;

public class WrappedObjOp {

	public static void main(String[] args) {
		Integer i=128;
		Integer i1=127;
		System.out.println(i==i1);
		System.out.println("");
		
		Byte b=127;
		Byte b1=127;
		System.out.println(b==b1);
		System.out.println("");
		
		Byte b2=100;
		Byte b3=127;
		System.out.println(b==b1);
		System.out.println();
		
		Short s=32767;
		Short s1=32767;
		System.out.println("");
//		Long l=;
//		Long l1=3;
//		System.out.println(l=l1);
		
		Float f=12345.0f;
		Float f1=12345.0f;
		System.out.println(f==f1);
		System.out.println("");
		
		Double d=456435437.0;
		Double d1=456435437.0;
		System.out.println(d==d1);
		System.out.println("");
		
		Boolean bb=true;
		Boolean bb1=false;
		System.out.println(bb==bb1);
		

	}

}
