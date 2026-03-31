package corejavaproject;

public class Operators1 {

	public static void main(String[] args) {
		int m=0;
		System.out.println(m++ + ++m - ++m + --m - m-- + m++ + ++m);
		
		int a=1;
		int b=1;
		System.out.println(a++ - --b + a++ * ++b + --b - --a + a++ + b++);
		
		int x=1; int y=1; int z=-2;
		System.out.println(x++*y++ - z-- +y*x-- - --z*y);
		

	}

}
