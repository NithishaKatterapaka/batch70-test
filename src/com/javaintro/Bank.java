package com.javaintro;

public class Bank {

	static int accountNo = 123450;
	String userName;
	int phoneNo;
	int balance;
	{

		accountNo = accountNo + 1;
	}

	public static void main(String[] args) {
		System.out.println("persons details");
		System.out.println("****First person Details*****");
		Bank b1 = new Bank();
		b1.userName = "ramu";
		b1.phoneNo = 1234567890;
		b1.balance = 1000;

		System.out.println("UserName : " + b1.userName);
		System.out.println("PhoneNo :" + b1.phoneNo);
		System.out.println("balance :" + b1.balance);
		System.out.println("AC/No:" + b1.accountNo);
		

		System.out.println("****Second person Details****");
		Bank b2 = new Bank();
		b2.userName = "rishi";
		b2.phoneNo = 123456789;
		b2.balance = 3000;

		System.out.println("UserName : " + b2.userName);
		System.out.println("PhoneNo :" + b2.phoneNo);
		System.out.println("balance :" + b2.balance);
		System.out.println("AC/No:" + b2.accountNo);
		

		System.out.println("****Third person Details****");
		Bank b3 = new Bank();
		b3.userName = "krishna";
		b3.phoneNo = 223456789;
		b3.balance = 4000;

		System.out.println("UserName : " + b3.userName);
		System.out.println("PhoneNo :" + b3.phoneNo);
		System.out.println("balance :" + b3.balance);
		System.out.println("AC/No:" + b2.accountNo);
		
		
		System.out.println("****Forth person Details****");
		Bank b4 = new Bank();
		b4.userName = "Esha";
		b4.phoneNo = 1233456789;
		b4.balance = 3300;

		System.out.println("UserName : " + b4.userName);
		System.out.println("PhoneNo :" + b4.phoneNo);
		System.out.println("balance :" + b4.balance);
		System.out.println("AC/No:" + b4.accountNo);

	}

}
