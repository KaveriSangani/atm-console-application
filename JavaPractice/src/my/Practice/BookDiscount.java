package my.Practice;
import java.util.Scanner;
public class BookDiscount {
	int BookId;
	String Title;
	String Author;
	double Price;
	double discountPercentage;
	void Book() {
		
	}
	
	public static void main(String args[]) {
		BookDiscount book=new BookDiscount();
//		BookDiscount book=new BookDiscount();
		book.BookId=102;
		book.Title="The way of life";
		book.Author="RamaKrishna";
		book.Price=5000;
		book.discountPercentage=0.10;
		System.out.println(book.BookId);
		System.out.println(book.Title);
		System.out.println(book.Author);
		double disAmo=book.discountPercentage*book.Price;
		System.out.println(disAmo);
		double total=book.Price-disAmo;
		System.out.println(total);
	}
}
