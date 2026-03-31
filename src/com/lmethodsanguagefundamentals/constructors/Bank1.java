package com.lmethodsanguagefundamentals.constructors;

public class Bank1 {
	String accountno;
	String holdername;
	double balance;
	String branch;

	Bank1() {
		this("accountno");
		System.out.println("No arg constructor called");
	}

	Bank1(String accountno) {
		this(accountno, "holdername");
		System.out.println("One  arg constructor called");
	}

	Bank1(String accountno, String holdername) {
		this(accountno, holdername, 50000);
		System.out.println("Two  arg constructor called");
	}

	Bank1(String accountno, String holdername, double balance) {
		this(accountno, holdername, balance, "branch");
		System.out.println("Three  arg constructor called");
	}

	Bank1(String ano,String holdername,double balance,String branch){
    	
    	System.out.println("Fourth  arg constructor called");
     this.accountno="34563456";
     this.holdername="Yellaiah";
     this.balance=50000;
     this.branch="Hyderabad";
    }

	public static void main(String[] args) {

		Bank1 b1 = new Bank1();
		System.out.println("Account Number is              :" + b1.accountno);
		System.out.println("Holder Name is                 :" + b1.holdername);
		System.out.println("Balance  is                    :" + b1.balance);
		System.out.println("Branch name is                 :" + b1.branch);
	}
}