package com.mocktest;


	class A{
		B b;
		protected void finalize() throws Throwable{
			System.out.println("finalize method call from A");
		}
	}
	class B{
		A a;
		protected void finalize() throws Throwable {
			System.out.println("finalize method call from B");
		}
	}
	
	public class MockTest1 {
	public static void main(String[] args) {
	MockTest1 m= new MockTest1();
	m=new MockTest1();
	A obj1 =new A();
	B obj2=new B();
	
	obj1 .b=obj2;
	obj2 .a=obj1;
	
	obj1=null;
	obj2=null;
	System.gc();

	}

}
