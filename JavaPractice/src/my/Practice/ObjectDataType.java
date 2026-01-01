package my.Practice;
import java.math.BigInteger;
import java.math.BigDecimal;
class Dog{
	String name="puppy";
}
public class ObjectDataType {
	String s="kaveri hello";
	
	BigInteger bi=new BigInteger("17898797694870598564383698");
	BigDecimal bd=new BigDecimal("7856874693907458954347497457");
	
//	int to Integer : Primitive to wrapper --> Auto-Boxing
	Integer i=10;
	
	//coverting of wrapper object to primitive data types is called auto-unboxing
	int i2=i;
	
	Float f;
	Character c;
	Dog d=new Dog();
	
	
	
	class Employee{
		String ename="valli";
		int eid=12;
		double esalary=700000.00;
		int age=21;
		Address address=new Address();
	}
	class Address{
		int flatno=128;
		String plotname;
		String street;
		String city;
	}
	Employee emp=new Employee();
	public static void main(String[] args) {
		ObjectDataType dt=new ObjectDataType();
		System.out.println(dt.s);
		System.out.println(dt.bi);
		System.out.println(dt.bd);
		System.out.println(dt.i);
		System.out.println(dt.i2);
		System.out.println(dt.f);
		System.out.println(dt.c);
		System.out.println(dt.d.name);
		
		System.out.println(dt.emp.address.flatno);
		
	}

}
