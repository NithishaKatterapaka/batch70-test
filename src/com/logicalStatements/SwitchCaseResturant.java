package com.logicalStatements;

import java.util.Scanner;

public class SwitchCaseResturant {

	public static void main(String[] args) {
		System.out.println("------------WelCome To Vcube Resturant----------");
		Scanner sc=new Scanner(System.in);
		String sel;
		double totalBill=0;
		do {
			double price=0;
			 String itemName = "";
			
			System.out.println("\nCategories:veg/nonveg/drinks/dessert");
			System.out.println("Enter Category  :");
			String cate=sc.next().toLowerCase();
			
			
			switch(cate) {
			case"veg"->{
				System.out.println("\n---VEG MENU---");
				System.out.println("1.Paneer Butter Masala-200");
				System.out.println("2.Veg Biryani-180");
				System.out.println("3.Masala Dosa-80");
				System.out.println("4.Veg Pulao-180");
				System.out.println("5.Veg Sandwitch-60");
				
				System.out.println("Enter Item Number :");
				int vegItem=sc.nextInt();
				
				switch(vegItem) {
				case 1->{
					System.out.println("You Selected Paneer Butter Masala");
					price=200;
				}
				case 2->	{
					System.out.println("You Selected Veg Biryani");
		            price=180;
				}
				case 3->{
					System.out.println("You Selected Masala Dosa");
					price=80;
				}
				case 4->{
					System.out.println("You Selected Veg Pulao");
					price=180;
				}
				case 5->{
					System.out.println("You Selected Veg Sandwitch");
					price=60;
				}
				default -> System.out.println("Invalid item");
				}
				break;
				
		   case "nonveg"->{
					System.out.println("\n1. Chicken Biryani - 250");
					System.out.println("\n2. Chicken Butter Masala - 220");
					System.out.println("\n3. Fish Fry- 280");
					System.out.println("\n4. Mutton Biryani- 300");
					
					int nonvegItem=sc.nextInt();
					switch(nonvegItem) {
					case 1->{
						System.out.println("You Selected Chicken Biryani ");
						price=250;
					}
					case 2->{
						System.out.println("You Selected Chicken Butter Masala ");
						price=220;
					}
					case 3->{
						System.out.println("You Selected Fish Fry ");
						price=280;
					}
					case 4->{
						System.out.println("You Selected Mutton Biryani ");
						price=300;
					}
					default -> System.out.println("Invalid item");
                    }
                    break;
				
				case "drinks"->{
					System.out.println("\n1. Coffee - 20");
					System.out.println("2.Cold Coffee - 50");
					System.out.println("3. Soft Drink - 40");
					System.out.println("4. Mango Juice - 30");
					
					int drinkItem=sc.nextInt();
					switch(drinkItem) {
					case 1->{
						System.out.println("You Selected Coffe");
						price=20;
					}
					case 2->{
						System.out.println("You Selected Cold Coffe");
						price=50;
					}
					case 3->{
						System.out.println("You Selected Soft Drink");
						price=40;
					}
					case 4->{
						System.out.println("You Selected Mango Juice");
						price=30;
					}
					
					default -> System.out.println("Invalid item");
					
					}
					break;
					
					case "dessert"->{
						System.out.println("\n1. Ice Cream - 70");
						System.out.println("\n2. Gulab Jamun - 40");
						System.out.println("\n3. Cakes - 90");
						System.out.println("\n4. Basundi - 60");
                   
						int desItem = sc.nextInt();
	                    switch (desItem) {
	                    case 1->{
	                    	System.out.println("You Selected Ice Cream With Chacolate");
	                    	price=70;
	                    }
	                    case 2->{
	                    	System.out.println("You Selected Gulab Jamun");
	                    	price=40;
	                    }
	                    case 3->{
	                    	System.out.println("You Selected Cakes Jamun");
	                    	price=90;
	                    }
	                    case 4{
	                    	System.out.println("You Selected Basundi ");
	                    	price=60;
	                    }
	                    default -> System.out.println("Invalid item");
	                    }
	                    break;
 
	                default:
	                    System.out.println("Invalid category");
	            }
                    if(price >0) {
                    	System.out.println("Enter Quantity:");
                    	int qty=sc.nextInt();
                    	
                    	double amount=price*qty;
                    	double gst=amount*0.05;
                    	double total=amount+gst;
                    	
                    	totalBill+=total;
                    	System.out.println("\n Item:"+itemName);
                    	System.out.println("Price:"+price);
                    	System.out.println("Quatity:"+qty);
                    	System.out.println("Amount:"+amount);
                    	System.out.println("GST(5%):"+gst);
                    	System.out.println("Total:"+total);
                    	 System.out.println("Running Total Bill: " + totalBill);
                    }
                    System.out.print("\nDo you want to continue? (Y/N): ");
                    	 sel=sc.next();
                    }while(sel.equalsIgnoreCase("y"));
                    System.out.println("\nFinal Bill Amount"+totalBill);
                    System.out.println("Thank You! Visit Again 😊");

                    sc.close();
		   

				
			}
	}
