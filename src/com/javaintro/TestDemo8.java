package com.javaintro;

public class TestDemo8 {
	
//	Native methods do not specify a body
	native void hello();
	void main() {
		System.out.println("instance main method called");
	}


	public static void main(String[] args) {
		
		System.out.println("static main method called");
		TestDemo8 t = new TestDemo8();
		t.main();

	}

}
