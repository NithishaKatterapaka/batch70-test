package corejavaproject;

public class Count {
	int a = 6657;
	int a1 = a / 1000;
    int b= 657;
	int b1 = b / 100;
    int c=57;
	int c1 = c/ 10;
    int e = 7;
	int e1 = (a / 1) % 10;

	public static void main(String[] args) {
		Count c = new Count();
		System.out.println("number of thousands:" + c.a1);
		System.out.println("number of hundreds:" + c.b1);
		System.out.println("number of tens:" + c.c1);
		System.out.println("number of ones:" + c.e1);
	}

}
