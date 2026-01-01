package my.Practice;
public class Car {
	String model;
	double pricePerDay;
	int days;
	Car(String model,double pricePerDay){
		this.model=model;
		this.pricePerDay=pricePerDay;
		this.days=1;
	}
	Car(String model,double pricePerDay,int days){
		this.model=model;
		this.pricePerDay=pricePerDay;
		this.days=days;
	}
	public static void main(String[] args) {
		System.out.println("main method started! ");
		Car c=new Car("kia",3000.00);
		c.display();
		Car c1=new Car("BMW",5000.00,7);
		c1.display();
	}
	void display(){
		System.out.println("*****************************");
		System.out.println("model of the car :"+model);
		double rent=pricePerDay*days;
		System.out.println(" car rent :"+rent);
	}

}
