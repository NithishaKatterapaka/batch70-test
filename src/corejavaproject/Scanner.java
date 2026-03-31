package corejavaproject;

public class Scanner {
	int amu = 6688;
	int amu1 = amu/2000;
	int amu2 = amu-amu1*2000;
	int amu3 = amu2/500;
	int amu4 = amu2-amu3*500;
	int amu5 = amu4/200;
	int amu6 = amu4-amu5*200;
	int amu7 = amu6/100;
	int amu8 = amu6-amu7*100;
	int amu9 = amu8/50;
	int amu10 = amu8-amu9*50;
	int amu11 = amu10/20;
	int amu12 = amu10-amu11*20;
	int amu13 = amu12/10;
	int amu14 = amu12-amu13*10;
	int amu15 = amu14/5;
	int amu16 = amu14-amu15*5;
	int amu17 = amu16/2;
	int amu18 = amu16-amu17*2;
	int amu19 = amu18/1;
	int amu20 = amu18-amu19*1;

	public static void main(String[] args) {
		Scanner s = new Scanner();
		System.out.println("Number of Twothousands :" + s.amu1);
		System.out.println("The Remaining Amount :" + s.amu2);

		System.out.println("Number of Five Hundreds :" + s.amu3);
		System.out.println("The Remaining Amount :" + s.amu4);

		System.out.println("Number ofTwo Hundreds :" + s.amu5);
		System.out.println("The Remaining Amount :" + s.amu6);

		System.out.println("Number of Hundreds :" + s.amu7);
		System.out.println("The Remaining Amount :" + s.amu8);
		System.out.println("Number of Fifties :" + s.amu9);
		System.out.println("The Remaining Amount :" + s.amu10);
		System.out.println("Number of Twenties :" + s.amu11);
		System.out.println("The Remaining Amount :" + s.amu12);
		System.out.println("Number of Tens :" + s.amu13);
		System.out.println("The Remaining Amount :" + s.amu14);
		System.out.println("Number of Fives :" + s.amu15);
		System.out.println("The Remaining Amount :" + s.amu16);
		System.out.println("Number of twos:" + s.amu17);
		System.out.println("The Remaining Amount :" + s.amu18);
		System.out.println("Number of Ones :" + s.amu19);
		System.out.println("The Remaining Amount :" + s.amu20);

	}

}
