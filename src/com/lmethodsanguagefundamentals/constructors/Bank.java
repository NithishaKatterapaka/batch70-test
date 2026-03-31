package com.lmethodsanguagefundamentals.constructors;

public class Bank {
	String name;
	String code;
	int age;
	double damount;
	double withdra;
   
	
	Bank(String name,String code,int age,double damount,double withdra){
		this.name=name;
		this.code=code;
		this.age=age;
		this.damount=damount;
		this.withdra=withdra;
		System.out.println("    ");
	}
	public static void main(String[] args) {
		Bank b= new Bank("Yellaiah","5643728",28,30000,2000);
        b.display();
        
        Bank b1= new Bank("Pushpa","55478228",27,40000,4000);
        b1.display();
	}
    void display() {
    	System.out.println("Customer Name :"+name);
    	System.out.println("IFSC code :"+code);
    	System.out.println("Customer Age :"+age);
    	System.out.println("Deposite Amount :"+damount);
    	System.out.println("Withdra Amount :"+withdra);
    	System.out.println("Balance Amount:");
    	System.out.println(damount-withdra);
    	}
}
