package corejavaproject;

public class Book {

	String name;
	String authorname;
	int price;
	String releasedon;

	Book() {
		this("name");
		System.out.println("NO arg construction");
	}

	Book(String name) {
		this(name, "authorname");

		System.out.println("One arg constructor called");
	}

	Book(String name, String authorname) {
		this(name, authorname,200);
		System.out.println("Two arg constructor called");
	}

	Book(String name,String authorname,int price){
		this( name,authorname, 200,"releasedon");
		System.out.println("Tree arg constructor called");
	}

	Book(String name, String authorname, int price, String releasedon) {
		System.out.println("Four arg constructor called");
		this.name = "Silence";
		this.authorname = "Rk Narayana";
		this.price = 2000;
		this.releasedon = "june-29-1990";
	}

	public static void main(String[] args) {

		Book b = new Book();
		System.out.println("Book name           :" + b.name);
		System.out.println("Book Authorname     :" +b. authorname);
		System.out.println("Book Price          :" +b. price);
		System.out.println("Book Released On    :" +b.releasedon);

		
		
	}

	
}


