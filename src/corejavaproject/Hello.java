package corejavaproject;

public class Hello {
	static void addition(int n, int n1) {
		int sum = n + n1;
		System.out.println("Addition is:" + sum);
		subtraction(sum,n1);
	}

	static void subtraction(int n2, int n3) {
		int sub = n2 - n3;
		System.out.println("Subtraction is:"+sub);
		Hello h = new Hello();
		h.multiplication(sub, n3);

	}

	void multiplication(int n4, int n5) {
		int mul = n4 * n5;
		System.out.println("Multiplication is:"+mul);
		division(mul,n5);
	}
	void division(int n6,int n7) {
	     int div=n6/n7;
	     System.out.println("The Division  is:"+div);
	}
	public static void main(String[] args) {
		
		addition(5,4);
}
}