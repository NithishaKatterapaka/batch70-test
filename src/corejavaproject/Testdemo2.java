package corejavaproject;

public class Testdemo2 {
	public void y() {
		System.out.println("hii");
		p();
	}
	public void p() {
		System.out.println("guys");
		m();
	}
	public void m() {
		System.out.println("good morning");
		n();
	}
	public void n() {
		System.out.println("have a nice day");
	}
	public static void main(String[] args) {
		Testdemo2 t = new Testdemo2();
		t.y();

	}

}
