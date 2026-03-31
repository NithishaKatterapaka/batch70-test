package com.operators;

import java.util.Scanner;

public class OperatorCompansion {
	int p;
	

	public static void main(String[] args) {
		
    System.out.println("main method started");
    
    Scanner sc= new Scanner(System.in);
    
    
    
    System.out.println("enter a number");
    int p=sc.nextInt();
    System.out.println(+(+p));
    System.out.println(+(-p));
    System.out.println(+(p++));
    System.out.println(+(++p));
    System.out.println(+(p--));
    System.out.println(+(--p));
//  System.out.println(+)
	}

}
