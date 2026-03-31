package com.lmethodsanguagefundamentals.constructors;

public class Book1 {
	String title;
	String author;
	int price;
	String publisher;

	Book1() {
		this("name");
		System.out.println("No arg constructor called");
	}

	Book1(String title) {
		this(title, "author");
		System.out.println("One arg constructor called");
	}

	Book1(String name, String author) {
		this("title", author, 300);
		System.out.println("Two arg constructor called");
	}

	Book1(String name, String author, double price) {
		this(name, author, 300, "publisher");
		System.out.println("Tree arg constructor called");
	}

	Book1(String title, String author, double price, String publisher) {
		System.out.println("Four Arg Constructor called");
		this.title = "Can We be Strangers Again";
		this.author = "Srijeeth Shandilya";
		this.price = 300;
		this.publisher = "Sakshi";
	}

	public static void main(String[] args) {
		Book1 b = new Book1();
		System.out.println("Book Title is            :" + b.title);
		System.out.println("Author name Is           :" + b.author);
		System.out.println("Price  Is                :" + b.price);
		System.out.println(" Publish By              :" + b.publisher);

	}

}
