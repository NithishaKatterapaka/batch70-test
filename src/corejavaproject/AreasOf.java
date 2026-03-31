package corejavaproject;

import java.util.Scanner;

public class AreasOf {

	public static void main(String[] args) {
		AreasOf af = new AreasOf();
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Base Of The Triangle :");
		double base = sc.nextDouble();

		System.out.println("Enter Height Of The Triangle:");
		float height = sc.nextFloat();

		double atri = af.findAreaOftriangle(base, height);
		System.out.println("Area of Triangle is:" + atri);

		System.out.println("Enter Radius Of The Circle:");
		double radius = sc.nextDouble();

		double acir = findAreaOfcircle(Math.PI, radius);
		System.out.println("Area of Circle:" + acir);

		System.out.println("Enter Sides Of The Square:");
		double side = sc.nextDouble();

		double asqr = findAreaOfsquare(side);
		System.out.println("Area of Square:" + asqr);

		System.out.println("Enter Length of the Rectangle is :");
		double length = sc.nextDouble();

		System.out.println("Enter Breadth of the Rectangle is:");
		double breadth = sc.nextDouble();

		double ar = af.findAreaOfRectangle(length, breadth);
		System.out.println("Area of the Rectangle is :" );
		
		sc.close();

	}

	double findAreaOftriangle(double b, double h) {
		double atri = 0.5 * b * h;
		return atri;
	}

	static double findAreaOfcircle(double d, double r) {
		double acir = Math.PI * r * r;
		return acir;
	}

	static double findAreaOfsquare(double s) {
		double asqr = s * s;
		return asqr;
	}

	double findAreaOfRectangle(double l, double b) {
		
		return l*b;
	}
}
