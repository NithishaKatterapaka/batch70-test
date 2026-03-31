package com.lmethodsanguagefundamentals.constructors;

public class Employee2 {
	String name;
	int id;
	double salary;
	String department;
	
	Employee2(){
		
		this("name");
		System.out.println("No arg constructor called");
	}

	
	Employee2(String name){
		this(name,1234);
		System.out.println("One arg constructor called");
	}
	
	Employee2(String name,int id){
		this(name,id,70000);
		System.out.println("Two arg constructor called");
	}
	
	Employee2(String name,int id,double salary){
		this(name,id,salary,"department");
		System.out.println("Tree arg constructor called");
	}
	
	Employee2(String name,int id ,double salary,String department){
		System.out.println("Final Arg  Construccto called");
	    this.name="Manusha";
	    this.id=1234;
	    this.salary=70000;
	    this.department="Testing";
	}
	public static void main(String[] args) {
		
    Employee2 e2=new Employee2();
	System.out.println("Employee name is        :"+e2.name);
	System.out.println("Employee Id   is        :"+e2.id);
	System.out.println("Employee salary is      :"+e2.salary);
	System.out.println("Employee Department is  :"+e2.department);

}
}
