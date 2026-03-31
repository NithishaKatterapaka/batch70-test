package com.javaintro;

public class TriangleOfArea {
	double b;
	double h;
	double area;
	

	public static void main(String[] args) {
		TriangleOfArea ta = new TriangleOfArea();
		ta.b=30;
		ta.h=50;
		ta.area=0.5* ta.b *ta. h;
		System.out.println("Area of triangle:" + ta.area);
	}

}
