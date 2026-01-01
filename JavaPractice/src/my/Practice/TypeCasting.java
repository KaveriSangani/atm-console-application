package my.Practice;

public class TypeCasting {

	public static void main(String[] args) {
		double amount=1000;
		float exchangeRate=0.0123f;
		double convert=exchangeRate;
		double total=convert*amount;
		System.out.println("total amount "+total);
		System.out.println(convert);

	}

}
