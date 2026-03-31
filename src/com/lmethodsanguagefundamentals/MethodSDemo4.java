package com.lmethodsanguagefundamentals;
//no arguments +no return type
public class MethodSDemo4 {
	
//	instance method
//	no return type+no arguments
	 void greet(){
		 System.out.println("Good Morning, Have a Great day");
		
	}
	 
	static void welcome() {
		 System.out.println("Welcome");
	 }

	public static void main(String[] args) {
	System.out.println("Main method Started");
	
//	Cannot make a static reference to the non-static method greet () from the MethodsDemo4
//	greet();//calling the method
	
//	if we want to call instance methods inside a static area,
//	we must need to create an object of a class and we can call by using object reference variable
	MethodSDemo4 m4= new MethodSDemo4();
	m4.greet();
	
//	static method we can call directly
//	and also we can call by class name
	welcome();
	
	MethodSDemo4.welcome();
	m4.welcome();
	System.out.println("Main method ended !");
	}
}
