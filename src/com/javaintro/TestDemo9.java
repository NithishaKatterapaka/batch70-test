package com.javaintro;

public class TestDemo9 {
	
	protected void finalize() throws Throwable{
	System.out.println("finalized method called!!");
	}
	 static TestDemo9 t = new TestDemo9();
	 
	 static void hello() {
		 System.out.println("Hello Method starteded");
		 TestDemo9 t5 =new TestDemo9();
		 System.out.println(t5);
		 System.out.println("Hello method ended");
	 }
	 
	public static void main(String[] args) {
				
		TestDemo9 t1 = new TestDemo9();
		 TestDemo9 t2 = new TestDemo9();
		 TestDemo9 t3 = new TestDemo9();

		
//com.javaintro.TestDemo9@65b3120a
//		 System.out.println(t1);
//		com.javaintro.TestDemo9@6f539caf
//	System.out.println(t2);
//	com.javaintro.TestDemo9@79fc0f2f
//	System.out.println(t3);
//		com.javaintro.TestDemo9@50040f0c
//       System.out.println(t);
      
       t1 = null;//nullify the object
       TestDemo9 t4 = new TestDemo9();
       t4 = t2;//Re-assign
       
       new TestDemo7();//Anonymous object
       hello();//objects inside the methods eligible for Garbage 
     
   	System.out.println(t1);		
   	System.out.println(t2);//6f539caf
   	System.out.println(t3);//79fc0f2f
   	System.out.println(t);//2dda6444
    System.out.println(t4);
//  Runs the garbage collector in the Java Virtual Machine.

//Calling the gc method suggests that the Java Virtual Machine expend
//effort toward recycling unused objects in order to make the memory they 
//  currently occupy available for reuse by the Java Virtual Machine.        
System.gc();
       
	}

}
