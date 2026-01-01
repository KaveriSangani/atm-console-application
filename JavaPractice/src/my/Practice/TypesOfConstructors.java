package my.Practice;

public class TypesOfConstructors {
	String brand;
	String color;
	int ram;
	TypesOfConstructors(){
		this("Y51A");
		System.out.println("No-Arguments are called ");
	}
	TypesOfConstructors(String Brand){
		this(Brand,"Blue");
		this.brand=Brand;
		System.out.println("1 arg are called");
	}
	TypesOfConstructors(String brand,String color){
		this(brand,color,8);
		this.brand=brand;
		this.color=color;
		System.out.println("2 arg are called");
	}
	TypesOfConstructors(String brand,String color,int ram){
		this.brand=brand;
		this.color=color;
		this.ram=ram;
		System.out.println("3rd arg are called");
		
	}
	public static void main(String[] args) {
		TypesOfConstructors c=new TypesOfConstructors();
		c.show();
	}
	void show() {
		System.out.println("**********************");
		System.out.println(brand);
		System.out.println(color);
		System.out.println(ram);
	}
	
}
