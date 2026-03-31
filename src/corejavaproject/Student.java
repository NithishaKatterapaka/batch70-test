package corejavaproject;
import java.util.Scanner;

public class Student {
	String name;
	double marks1;
	double marks2;
	double marks3;
	String branch;
	int total;
	
	Student(String name,double marks1,double marks2,double marks3,String branch){
		this.name=name;
		this.marks1=marks1;
		this.marks2=marks2;
		this.marks3=marks3;
		this.branch=branch;
		
//		System.out.println(marks1+marks2+marks3);
//		System.out.println((marks1+marks2+marks3)/2);
//		System.out.println("*****************");
	}

	public static void main(String[] args) {
//		Scanner sc= new Scanner(System.in);
//		String name=sc.next();
//		System.out.println("Enter Name is:");
//		double marks1=sc.nextDouble();
//		System.out.println("Enter Marks for Subject 1 is:");
//		double marks2=sc.nextDouble();
//		System.out.println("Enter Marks for Subject 2 is:");
//		double marks3=sc.nextDouble();
//		System.out.println("Enter Marks for Subject 3 is:");
//		String branch=sc.next();
//		System.out.println("Enter Branch name is:");
		Student s= new Student("Rahul",95,96,98,"ECE");
        s.show();
        s.totalMarks();
        s.avg();
        
        Student s1=new Student("Virat",95,91,94,"CSC");
        s1.show();
        s1.totalMarks();
        s1.avg();
	}
 
	void show() {
		System.out.println(name);
		System.out.println(marks1);
		System.out.println(marks2);
		System.out.println(marks3);
		System.out.println(branch);
	}
	
	 void totalMarks() {
		 System.out.println("Total Marks :");
		 System.out.println(marks1+marks2+marks3);
}
	 void avg() {
		 
		 System.out.println("Average is:");
		 System.out.println((marks1+marks2+marks3)/2);
	 }
}
