package my.Practice;
import java.math.BigInteger;
import java.math.BigDecimal;
public class WrapperClasses {
	BigInteger a=new BigInteger("10");
	BigInteger b=new BigInteger("5");
	BigInteger c=new BigInteger("3");
	String a2=a.toString();
	BigDecimal bd2=new BigDecimal(a);
	BigDecimal bd1=new BigDecimal(a2);
	BigDecimal bd=new BigDecimal("40");
	BigDecimal f1=new BigDecimal("7687453763498749080");
	BigDecimal f2=new BigDecimal("746735476658438797394797984");
	BigDecimal dividend=new BigDecimal("100");
	BigDecimal divisor=new BigDecimal("5");
	public static void main(String[] args) {
		WrapperClasses w=new WrapperClasses();
//		For Big Integer ************************************
		BigInteger d=w.a.add(w.b);
		System.out.println(d);
		
		BigInteger d1=d.subtract(w.c);
		System.out.println(d1);
		
		BigInteger mul=d1.multiply(w.c);
		System.out.println(mul);
		
		System.out.println(w.a.mod(w.c));
		
		
//		For Big Decimal *************************************
		System.out.println("For adding : "+w.f1.add(w.f2));
		System.out.println("For multiply : "+w.f1.multiply(w.f2));
//		System.out.println("For division : "+w.f1.divide(w.f2));
		System.out.println("for subtract : "+w.f1.subtract(w.f2));
//		System.out.println("for modulus : "+w.f1.(w.f2));
		
		
//		The method divide(BigDecimal, int, int) from the type BigDecimal is deprecated since version 9
		BigDecimal quo=w.dividend.divide(w.divisor,2,7);
		System.out.println("For division : "+quo);
		
//		For decimal and integer values******************************
//		The method add(BigInteger) in the type BigInteger is not applicable for the arguments (BigDecimal)
		
		
//		System.out.println(w.a.multiply(w.f1));
//		biginteger to bigdecimal
		System.out.println(w.bd1.add(w.bd));
		
		
	}

}
