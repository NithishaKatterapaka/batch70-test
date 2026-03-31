package com.javaintro;

public class Book {
	int bookid;
	String title;
	String authorname;
	double actualprice;
	double price;
	double totalprice;

	public static void main(String[] args) {
		System.out.println("*****first book******");
		Book b = new Book();
	}
		{

			bookid = 123;
			title = "The Guide";
			authorname = "R.K.Narayan";
			actualprice = 250;
			price = actualprice * 10 / 100;
			totalprice = actualprice - price;
		
			System.out.println("BookId:"+bookid);
			System.out.println("Title:"+title);
			System.out.println("Authorname:"+authorname);
			System.out.println("ActualPrice:"+actualprice);
			System.out.println("Price:"+price);
			System.out.println("TotalPrice:"+totalprice);
			
		System.out.println("*****second book******");
		
		
			bookid = 124;
			title = "God ofSmall Things";
			authorname = "Arundhati Roy";
			actualprice = 350;
			price = actualprice* 10 / 100;
			totalprice = actualprice - price;
			System.out.println("BookId:"+bookid);
			System.out.println("Title:"+title);
			System.out.println("Authorname:"+authorname);
			System.out.println("ActualPrice:"+actualprice);
			System.out.println("Price:"+price);
			System.out.println("TotalPrice:"+totalprice);
			
		}
	}


