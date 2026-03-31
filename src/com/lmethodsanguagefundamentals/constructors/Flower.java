package com.lmethodsanguagefundamentals.constructors;

public class Flower {

	class Rose {
		String name;
		String color;

		Rose(String name, String color) {
			this.name = name;
			this.color = color;
		}
	}

	class Lilly extends Rose {

		String name1;
		String clr;

		Lilly(String name1, String clr) {
			super("Red Rose", "Red");
			this.name1 = name1;
			this.clr = clr;

		}

		void display() {
			System.out.println("Rose Name is    :" + name);
			System.out.println("Rose color is   :" + color);
			System.out.println("Lilly Name is   :" + name1);
			System.out.println("Lilly color is  :" + clr);
		}
	}

	public static void main(String[] args) {
		Flower f = new Flower();
		Lilly l = f.new Lilly("Lilly", "Pink");
		l.display();

	}

}
