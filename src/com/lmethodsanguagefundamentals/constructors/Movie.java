package com.lmethodsanguagefundamentals.constructors;

public class Movie {
	String moviename;
	String hero;
	String heroine;
	String director;
	String producer;
	double price;

	Movie() {
		System.out.println("No arg constructor called");

	}

	Movie(String moviename, String hero) {

		System.out.println("Parameterized constructor called");
		this.moviename = moviename;
		this.hero = hero;
	}

	Movie(Movie m, String heroine, String director) {

		System.out.println("Three arg constructor called");
		this.moviename = m.moviename;
		this.hero = m.hero;
		this.heroine = heroine;
		this.director = director;
		
	}

	Movie(Movie m, String producer, double price) {

		System.out.println("Four arg constructor called");
		
		this.moviename = m.moviename;
		this.hero = m.hero;
		this.heroine = m.heroine;
		this.director = m.director;
		this.producer = producer;
		this.price = price;
	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		Movie m1 = new Movie();
		m1.display();

		Movie m2 = new Movie("RRR", "Ram");
		m2.display();

		Movie m3 = new Movie(m2, "Alia", "Rajamouli");
		m3.display();

		Movie m4 = new Movie(m3, "D V V Danayya", 50000000.0);
		m4.display();

		System.out.println("main method ended");
	}

	void display() {
		System.out.println("Movie Name is        :" + moviename);
		System.out.println("Name of the Hero     :" + hero);
		System.out.println("Name of the Heroine  :" + heroine);
		System.out.println("Name of the Director :" + director);
		System.out.println("Name of the Producer :" + producer);
		System.out.println("Budget for Movie     :" + price);
		System.out.println("**********************************");
	}
}
