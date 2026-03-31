package com.lmethodsanguagefundamentals.constructors;

public class Employee {
	String ename;
	int eid;
	int age;
	double salary;
	String rolename;
	
	Employee(String ename,int eid,int age,double salary,String fieldname){
		this.ename=ename;
		this.eid=eid;
		this.age=age;
		this.salary=salary;
		this.rolename=fieldname;
		
		System.out.println("   ");
	}

	public static void main(String[] args) {
		
		Employee e= new Employee("Manusha",1234,23,100000,"Testing role");
		e.show();
		
		Employee e1=new Employee("Nithisha",2345,24,80000,"Devoplement Role");
		e1.show();
		
		Employee e2= new Employee("Srinithya",1235,21,70000,"Software Engineer");
		e2.show();
	}
	void show() {
		System.out.println("Employee name is :"+ename);
		System.out.println("Employee Id is :"+eid);
		System.out.println("Employee age is :"+age);
		System.out.println("Employee Salary is :"+salary);
		System.out.println("Employee Role Name is : "+rolename);
	}

}
