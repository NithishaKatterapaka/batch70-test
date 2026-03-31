package caseStudy;

import java.util.Scanner;

public class FoodOrder {
	
	int orderid;
	String customername;
	String fooditem;
	int quantity;
	double price;

	FoodOrder() {
		this(0, "Guest");
		
	}

	FoodOrder(int orderid, String customername) {
		this(0, "Guest", "Not Selected");
		
	}

	FoodOrder(int orderid, String customername, String fooditem) {
		this(0, "Guest", "Not Selected", 1, 0);
		
	}

	FoodOrder(int oredrid, String customername, String fooditem, int quantity, double price) {
		
		this.orderid = 0;
		this.customername = "Guest";
		this.fooditem = "Not Selected";
		this.quantity = 1;
		this.price = 0;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		FoodOrder f=new FoodOrder();

        System.out.println("Enter Order ID:");
        int id = sc.nextInt();

        System.out.println("Enter Customer Name:");
        String name = sc.next();

        System.out.println("Enter Food Item:");
        String item = sc.next();

        System.out.println("Enter Quantity:");
        int quantity = sc.nextInt();

        System.out.println("Enter Price:");
        int price = sc.nextInt();

        Order o = new Order(id, name, item, quantity, price);
        
        System.out.println("Enter Extra Item Price:");
        String extraitem = sc.next();


        System.out.println("Enter Extra Item Price:");
        int extraPrice = sc.nextInt();

        f.addExtraItem(extraitem, extraPrice);

        System.out.println("\nOrder Details");
        f.display();
    }

		
 
		double calculateBill() {
		       double bill=quantity*price;
				
		        if(bill>1000) {
		    		bill=bill-(bill*10/100);
		    	}
		        
		      return bill;  
			 }

			 void addExtraItem(String item, int price) {
				this.fooditem=this.fooditem+","+item;
		        this.price=this.price+price;
			}
			
			
			void display() {
				System.out.println("Order Id             :" +orderid);
				System.out.println("Customer Name        :" +customername);
				System.out.println("Food Item            :" +fooditem);
				System.out.println("Quatity is           :" +quantity);
				System.out.println("Price is             :" +price);
				System.out.println("Total Bill           :"+calculateBill());
			
				
			}
		


	}


