package com.javaintro;

public class Family {

	int mage;
	String mname;

	static int houseNo;
	static String surname;

	public static void main(String[] args) {
		System.out.println("****Katterapaka's Family*****");

		houseNo = 800;
		surname = "Katterapaka";
		System.out.println("HouseNo :" + houseNo);
		System.out.println("Surname :" + surname);

		Family f1 = new Family();
		f1.mage = 40;
		f1.mname = "Yellaiah";
		System.out.println("HouseNo :" + houseNo);
		System.out.println("Surname :" + surname);
		System.out.println("Member Age :" + f1.mage);
		System.out.println("Member Name :" + f1.mname);

		Family f2 = new Family();
		f2.mage = 38;
		f2.mname = "Pushpa";
		System.out.println("HouseNo :" + houseNo);
		System.out.println("Surname :" + surname);
		System.out.println("Member Age :" + f2.mage);
		System.out.println("Member Name :" + f2.mname);

		Family f3 = new Family();
		f3.mage = 23;
		f3.mname = "Manusha";
		System.out.println("HouseNo :" + houseNo);
		System.out.println("Surname :" + surname);
		System.out.println("Member Age :" + f3.mage);
		System.out.println("Member Name :" + f3.mname);

		Family f4 = new Family();
		f4.mage = 22;
		f4.mname = "Nithisha";
		System.out.println("HouseNo :" + houseNo);
		System.out.println("Surname :" + surname);
		System.out.println("Member Age :" + f4.mage);
		System.out.println("Member Name :" + f4.mname);

	}

}
