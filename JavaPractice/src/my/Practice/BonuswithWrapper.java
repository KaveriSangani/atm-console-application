package my.Practice;
import java.math.BigInteger;
import java.math.BigDecimal;
public class BonuswithWrapper {
	Integer EId=12;
	String EName="valli";
	Double Salary=5000.00;
	String HireDate="12-july-25";
	Integer Expirence=2;
	Double Monthly=Salary*12;
	Double Bonus=0.10;
	{
		System.out.println(EId);
		System.out.println(EName);
		System.out.println(Salary);
		System.out.println(HireDate);
		System.out.println(Expirence);
		System.out.println("Total Annual salary is : ");
		System.out.println(Monthly);
		System.out.println("Total bonus is :");
		Double Annual_Bonus=Monthly*Bonus;
		System.out.println(Annual_Bonus);
		Double Total=Annual_Bonus+Monthly;
		System.out.println(Total);
	}
//	BigInteger b1=new BigInteger("11189934824");
//	BigDecimal bi=BigInteger.toString(b1);
	public static void main(String[] args) {
		BonuswithWrapper b=new BonuswithWrapper();
	
	}

}
