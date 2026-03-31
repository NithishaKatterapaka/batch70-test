package com.mocktest;

public class Test54 {

	static int test(int x) {
		return x++;
	}
	public static void main(String[] args) {
		
  int a= 5;
  System.out.println(test(a));
  System.out.println(a);
	}

}
