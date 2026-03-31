package com.operators;

public class InstanceOp {

	public static void main(String[] args) {
		Integer i1=10;
		System.out.println(i1 instanceof Integer);
		System.out.println(i1 instanceof Number);
		System.out.println(i1 instanceof Object);
		System.out.println();
		
		String s="Nithisha";
//		System.out.println(s instanceof Integer);//CE
		
		Number n=100;
		System.out.println(n instanceof Number);
		System.out.println(n instanceof Integer);
		System.out.println();
		
		Number n1=null;
		System.out.println(n1 instanceof Number);
		System.out.println(n1 instanceof Integer);
		System.out.println();
	}

}
