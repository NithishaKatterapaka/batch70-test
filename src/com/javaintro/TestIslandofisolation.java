package com.javaintro;
class A{
	B b;
	protected void finalize() throws Throwable{
		System.out.println("finalize called from A !");
	}
}
class B{
	A a;
	protected void finalize() throws Throwable{
		System.out.println("finalize called from B!");
}
}

public class TestIslandofisolation {

	public static void main(String[] args) {
		System.out.println("main method started!!");
		
		A obj1 = new A();
        B obj2 = new B();
        
        obj1.b = obj2;
        obj2.a = obj1;
         
        obj1 = null;
        obj2 = null;
        
     System.gc();
     System.out.println("main method ended");
	}

}
