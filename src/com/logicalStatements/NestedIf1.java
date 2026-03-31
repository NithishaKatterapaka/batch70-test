package com.logicalStatements;

import java.util.Scanner;

public class NestedIf1 {
	static String BTech;
	static String Bsc;
	static String Mca;

	public static void main(String[] args) {
		System.out.println("Welcome to V cube Naukari Portal");
		Scanner sc = new Scanner(System.in);

		System.out.println("Tell me about your name:");
		String name = sc.nextLine();
		System.out.println("Hello Ms." + name);
		System.out.println("Can you tell me your emai Id:");
		String email = sc.nextLine();
		System.out.println("Can you Provide Your Cantact details:");
		String cno = sc.next();
		System.out.println("Enter your Locatication:");
		String lo = sc.next();

		System.out.println("Enter your profile Type");
		boolean proStatus = sc.nextBoolean();
		if (!proStatus) {
			System.out.println("Okay We will Continue");
		
			System.out.println("If you have any experiance:");
			boolean exp = sc.nextBoolean();
			if (!exp) {
				System.out.println("Enter Company Name:");
				String ename = sc.next();
				System.out.println("Enter Job Role:");
				String jr = sc.next();
				System.out.println("How many years of experiance:");
				int ey = sc.nextInt();
				System.out.println("Your current Salary:");
				double sal = sc.nextDouble();

				System.out.println("Tell me About Your Qualification Details");
				System.out.println("Enter Graduation details :");
				String qua = sc.next();
				if (!(qua ==BTech)){// || qua =="Bsc" || qua =="Mca") {
					System.out.println("Your Eligible for the Further Process");
					System.out.println("Enter Your SSC Details:");
					System.out.println("Enter Your School name:");
					String sname = sc.next();
					System.out.println("Enter Your Marks Percentage:");
					double marks = sc.nextDouble();
					System.out.println("Enter Your INtermidate Details ");
					System.out.println("");
					System.out.println("Enter Your College name:");
					String iname = sc.next();
					System.out.println("Enter Your Marks Percentage:");
					double imarks = sc.nextDouble();
					System.out.println("");
					System.out.println("Enter Your Graduate Details ");
					System.out.println("Enter Your College name:");
					String gname = sc.next();
					System.out.println("Enter Your Marks Percentage:");
					double gmarks = sc.nextDouble();
					System.out.println("Have you done any projects..?");
					boolean pr = sc.nextBoolean();
					if (!pr) {
						System.out.println("Enter your project name");
						System.out.println("Enter your Technical Skills:");
						String tskl=sc.next();
						System.out.println("how much Salary Do you expected");
						double expsal = sc.nextDouble();
						if (expsal <= 50000.00 || expsal <= 20000.00) {
							System.out.println("We will Inform You !!");
						} else {
							System.out.println("Sorry!! All the best");
						}
					}
						else {
							System.out.println("Without project your not accepted");
						}
					} else {
						System.out.println("Your not eligible for this job");
					}
				} else {
					System.out.println("Thats okay!!");
				}
			} else {
				System.out.println("Sory!! All the best");
			}
		sc.close();
		}

	

	}

	
