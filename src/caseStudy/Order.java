package caseStudy;

public class Order {
	int orderid;
	String customername;
	String fooditem;
	int quantity;
	double price;

	Order() {
		this(0, "Guest");
		
	}

	Order(int orderid, String customername) {
		this(0, "Guest", "Not Selected");
		
	}

	Order(int orderid, String customername, String fooditem) {
		this(0, "Guest", "Not Selected", 1, 0);
		
	}

	Order(int oredrid, String customername, String fooditem, int quantity, double price) {
		
		this.orderid = 0;
		this.customername = "Guest";
		this.fooditem = "Not Selected";
		this.quantity = 1;
		this.price = 0;
	}

	public static void main(String[] args) {
		Order o = new Order();
		o.display();
		
		System.out.println("");
		
		Order o1 = new Order(0, "Guest", "Not Selected", 1, 0);
        
		o.display();
		o.calculateBill();
		o.addExtraItem("item",0);
		
		
		
		
		
//		Order o1 = new Order(0,"Guest");
//		o1.display();
//		
//		
//		Order o2 = new Order(0,"Guest","Notselected");
//		o.display();
//		
//		Order o3 = new Order(0,"Guest","Notselected",1,0);
//		o.display();
		
		
		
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
	   
		System.out.println("Total Bill           :");
		addExtraItem("item", 0);
		
	}
}
	

