package corejavaproject;

import java.util.Scanner;

public class Bank {

	String name;
	String accountNumber;
	double balance;
	double pin;
	
	
	void createAccount(String n,String acno,double bal,int p) {
		name = n;
		accountNumber=acno;
		balance=bal;
		pin=p;
		
		System.out.println("Account Created Successfully!!");
		
	}

	public static void main(String[] args) {
		System.out.println("Coustamer Details is:");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Your Name:");
		String name=sc.nextLine();
		
		System.out.println("Enter Account Number:");
		String acno=sc.nextLine();

		System.out.println("Enter Intial  Amount : ");
		double balance = sc.nextDouble();

		System.out.println("Enter Your pin number : ");
		int newpin = sc.nextInt();
		
		Bank b = new Bank();
		b.createAccount(name,acno,balance,newpin);
		
		System.out.println("\nEnter Your Deposite Amount : ");
		double dep = sc.nextDouble();
		b.deposite(dep);
		
		System.out.println("\nEnter Your Withdra Amount : ");
		double wdw = sc.nextDouble();
		b.withdraw(wdw);
		
		System.out.println();
		
		b.checkbalance();
		
		 System.out.println("\nEnter New PIN:");
	        int newPin = sc.nextInt();
	        b.pinchange(newPin);

		sc.close();
	}

	void deposite(double dep) {
		balance = balance +dep;
		System.out.println("Amount deposisted:" + dep);
		System.out.println("Your Blance Updated:" + balance);
	}

	void withdraw(double wdw) {
		balance = balance - wdw;
		System.out.println("Amount Withdrawn:" + wdw);
		System.out.println("Your withdraw Amount" + balance);
	}

	void checkbalance() {

		System.out.println("Your Balance Amount is:" + balance);
	}

	void pinchange(int newpin) {
		pin = newpin;
		System.out.println("Your pin Was Updated Successfully!!");

	}
}
