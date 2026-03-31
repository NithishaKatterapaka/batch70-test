package corejavaproject;

class Headmaster {
	String name = "Nithisha";

	void show() {

		System.out.println("name     :" + name);
	}

}

class Teacher extends Headmaster {
	int age = 15;

	void show() {
		System.out.println("age     :" + age);
		super.show();
	}

}

class Member extends Teacher {
	String classname = "10th";

	void show() {
		System.out.println("Classname   " + classname);
		super.show();
	}

}

public class Task extends Member {

	public static void main(String[] args) {
		System.out.println("main method started");
		Task t = new Task();
		t.show();

	}

}
