package com.lmethodsanguagefundamentals.constructors;

public class TestDemo2 {

	public static void main(String[] names) {
		System.out.println("main method started");
		
//		String to integer values we can use the below method.
		int i1=Integer.parseInt(names[0]);
		int i2=Integer.parseInt(names[1]);
		System.out.println(i1+i2);
		
		for(String n: names) {
			System.out.println(n);
		}
	}
	

}
