package corejavaproject;

class Testdemo1 {
	
	static int a=0;
	Testdemo1(){
		a=a+1;
	}

	public static void main(String[] args) {
		System.out.println(" method count");
		Testdemo1 t = new Testdemo1();
		Testdemo1 t1 = new Testdemo1();
		Testdemo1 t2 = new Testdemo1();
		Testdemo1 t3 = new Testdemo1();
		System.out.println( a);
	}

}
