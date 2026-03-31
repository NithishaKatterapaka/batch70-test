package corejavaproject;

public class Employee {
	
	String ename;
	int eid;
	double esalary;
	Employee(String ename,int eid,double esalary){
		this.ename=ename;
		this.eid=eid;
		this.esalary=esalary;
		System.out.println("**********************");
	}

	public static void main(String[] args) {
		Employee e=new Employee("Nithisha",101,500000);
        e.show();
        
        Employee e1=new Employee("Manusha",102,600000);
        e1.show();
        
        Employee e2=new Employee("Sri",103,500000);
        e2.show();
        
	}
void show() {
	System.out.println(ename);
	System.out.println(eid);
	System.out.println(esalary);
}
}
