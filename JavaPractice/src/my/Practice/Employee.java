package my.Practice;

public class Employee {
	int id;
	String name;
	double salary;
	Employee(){
		this.id=23;
		this.name="valli";
		this.salary=800000.00;
	}
	Employee(int id,String name,double salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	Employee(Employee e){
		this.id=e.id;
		this.name=e.name;
		this.salary=e.salary;
		
	}
	public static void main(String[] args) {
		Employee e2=new Employee();
		e2.show();
		Employee e=new Employee(34,"pavitra",700000.00);
		e.show();
		Employee e1=new Employee(e);
		e1.show();
	}
	void show() {
		System.out.println("**************");
		System.out.println("the id is :"+ id);
		System.out.println("the name of the employee :"+name);
		System.out.println("the salary :"+salary);
		
	}
}
