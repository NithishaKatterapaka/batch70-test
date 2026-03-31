package com.javaintro;

public class TestDemo7 {
static TestDemo7 t = new TestDemo7();

	

void method5() {
		System.out.println("method5 called");
	}

	static void method3() {
		System.out.println("method3 called");
//		TestDemo7 t = new TestDemo7();
		t.method5();
	}

	void method4() {
		System.out.println("method4 called");
	}

	static void method1() {
		System.out.println("method1 called");
        t.method2();
	}

//	methods directly
	//	In instance area, we can call static methods directly&also we can instance
void method2() {
		System.out.println("method2 called");
		method3();
		method4();
	}

	public static void main(String[] args) {
		System.out.println("main method started!!");
		method1();
	}

}
