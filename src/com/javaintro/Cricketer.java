package com.javaintro;

public class Cricketer {

// static variables
//	Declaration
	static int countryId;
	static String countryName;

//Non-static or instance variables or data
	int jerseyNo;
	String cricketerName;

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("Welcome To Indian Cricket Team!!");
		
//		Initializing the data
		countryId = 90;
		countryName ="India";
		

		
//		instance data, we cannot access inside the static area. 
//		how can we access instance data inside a main method or static methods..?
//		ans:Through objects creation with object reference variable.

//		object creation in java with a class and with new keyword
//		Cricketer is a class name
//		msd is object reference variable
		System.out.println("****** Object1 Info*****");
		Cricketer msd = new Cricketer();
		
		// Representing or accessing the static data
				System.out.println("country ID : " + countryId);// 0
				System.out.println("country Name): " + countryName);// null

		
		
//		initializing the instance data
		msd.jerseyNo = 7;
		msd.cricketerName = "Mahendra Singh Dhoni ";
		
//		Accessing the instance data
		System.out.println("Jersey Number : " + msd.jerseyNo);//0
		System.out.println("Cricketer Name : "+ msd.cricketerName);//null
		
		System.out.println("****** Object2 Info*****");
		Cricketer virat = new Cricketer();
		virat.jerseyNo = 18;
		virat.cricketerName="virat";
	      System.out.println("Country ID :" + countryId); //90
		System.out.println("Coutry Name : " + countryName); //India
		System.out.println(" Jersey No : " +  virat.jerseyNo); //0
		System.out.println("Cricjeter Name : " + virat.cricketerName);//null; 
		
		System.out.println("****** Object3 Info*****");
		Cricketer Klrahul = new Cricketer();
		Klrahul.jerseyNo = 1;
		Klrahul.cricketerName="Klrahul";
	      System.out.println("Country ID :" + countryId); //90
		System.out.println("Coutry Name : " + countryName); //India
		System.out.println(" Jersey No : " +  Klrahul.jerseyNo); //0
		System.out.println("Cricjeter Name : " + Klrahul.cricketerName);//null; 
		
		

		System.out.println("main method endeded!");
	}

}
