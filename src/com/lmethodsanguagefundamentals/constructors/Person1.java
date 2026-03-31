package com.lmethodsanguagefundamentals.constructors;


public class Person1 {
	String name;
	int age;
	long phone;
	public Person1() {
		System.out.println(" person  no arg  constructor called");
	}
   
	Person1(String name,int age,long phone){
		System.out.println("person 3 arg constructor called");
	}
	public static void main(String[] args) {
		System.out.println("main method started from person");
	}
 
}
class Customer extends Person{
	  Customer() {
		 System.out.println(" customer  no arg  constructor called");
	 }
	  Customer(String name,int age,long phone){
			System.out.println("person 3 arg constructor called");
		}
	public static void main(String[] args) {
		System.out.println("main method started from Customer");
//		Customer c1 =new Customer();
		Customer c2 =new Customer("Manu",22,9988776655L);
		System.out.println("main method ended from Customer");

}
}