package my.Practice;
import java.util.Scanner;
public class Product {
	int prodId;
	String prodName;
	double price;
	int quantity;
	double finalAmount;
	Product(int prodId,String prodName,double price,int quantity){
		this.prodId=prodId;
		this.prodName=prodName;
		this.price=price;
		this.quantity=quantity;
		this.finalAmount=price*quantity;
	}
	double calculateTotal() {
		double Cost=price*quantity;
		return Cost;
	}
	void applyCoupon(double discount) {
		double price=calculateTotal();
		double discountAmount=(price*discount)/100;
		discountAmount=price-discountAmount;
		this.finalAmount=discountAmount;
	}
	void displayProduct() {
		
		System.out.println("cust....l......]omerId is :"+prodId);
		System.out.println("customerName is :"+prodName);
		System.out.println("Product price is :"+price);
		System.out.println("Quantity of the products :"+quantity);
		System.out.println("Total cost is :"+finalAmount);
	}
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Give the customer requirements ");
	int prodId=sc.nextInt();
	sc.nextLine();
	String prodName=sc.nextLine();
	double price=sc.nextDouble();
	int quantity=sc.nextInt();
	Product p=new Product(prodId,prodName,price,quantity);
	double result=p.calculateTotal();
//	System.out.println(result)

	System.out.println("Enter the discount percentage: ");
	double discount=sc.nextDouble();
	p.applyCoupon(discount);
	p.displayProduct();
	}
}
