package my.Practice;
import java.util.Scanner;
class Flower {
	static Scanner sc=new Scanner(System.in);
	String flowerName;
	String flowerColor;
	int noOfFlowers;
	double flowerPrice;
	Flower(){
		System.out.println("the no arg constructor called from Flower!");
	}
	Flower(String flowerName,String flowerColor,int noOfFlowers,double flowerPrice){
		this.flowerName=flowerName;
		this.flowerColor=flowerColor;
		this.noOfFlowers=noOfFlowers;
		this.flowerPrice=flowerPrice;
	}
	void display(){
		System.out.println("***Flower Details********************");
		System.out.println("name of the flower :"+flowerName);
		System.out.println("color of the flower :"+flowerColor);
		System.out.println("no of flowers :"+noOfFlowers);
		System.out.println("each flower price :"+flowerPrice);
		System.out.println("price for the flowers taken :"+(noOfFlowers*flowerPrice));
	}
	
}
class Rose extends Flower{
	String gardenName;
	Rose(){
		super();
		System.out.println("the no arg constructor called from Rose!");
	}
	Rose(String gardenName,  String flowerName, String flowerColor,int noOfFlowers,double flowerPrice){
		super(flowerName,flowerColor, noOfFlowers,flowerPrice);
		this.gardenName=gardenName;
	}
	void show(){
		super.display();
		System.out.println("*******************************");
		System.out.println("name of the garden :"+gardenName);
	}
	
	public static void main(String args[]) {
		System.out.println("enter flower details****************");
		String flowerName=sc.nextLine();
		String flowerColor=sc.nextLine();
		int noOfFlowers=sc.nextInt();
		double flowerPrice=sc.nextDouble();
		Flower f1=new Flower(flowerName,flowerColor,noOfFlowers,flowerPrice);
		f1.display();
		
		
		System.out.println("********************");
		System.out.println("the main method called from Rose");
		String gardenName=sc.nextLine();
		flowerName=sc.nextLine();
		flowerColor=sc.nextLine();
		sc.nextLine();
		flowerPrice=sc.nextInt();
		
		Rose r1=new Rose(gardenName, flowerName,flowerColor,noOfFlowers, flowerPrice);
		r1.show();														
	}
	
}
