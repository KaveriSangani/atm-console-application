package my.Practice;
import java.util.Scanner;
import java.math.BigInteger;
public class AllDataTypes {
	//-128 to 127
	byte b=(byte)130; //Explicit type casting
	
	//-32768 to 32767
	short s=b; //implicit type casting
	
//	4byte=32 bits=> 2147483648;
//	The literal 2147483649 of type int is out of range
	int i=-2147483648;   //-2147483648 to 2147483647
	int i2='A';
	long l=999999999999999999L;
	
//	4 bytes: 32 bits
	float f=100.5758587665858768757687f;
	float f1=(float)100.50;
	
//	8byte: 64bits
	double d=1209795678.97886775665435678898777347674378737674765745784597695686788345678234676381676464783567865764875674587467654786486d;
	
//	2bytes =16bits =>32767_+32768 =>65535
	char ch='A';
	char ch2='2';
	char ch1=65532;
	char ch3=65;
	boolean boo=false;
	
	
	public static void main(String[] args) {
		AllDataTypes dt=new AllDataTypes();
		System.out.println(dt.b);
		System.out.println(dt.s);
		System.out.println(dt.i);
		System.out.println(dt.i2);
		System.out.println(dt.l);
		System.out.println(dt.f);
		System.out.println(dt.f1);
		System.out.println(dt.d);
		System.out.println(dt.ch);
		System.out.println(dt.ch1);
		System.out.println(dt.ch2);
		System.out.println(dt.ch3);
		System.out.println(dt.boo);
	}

}
