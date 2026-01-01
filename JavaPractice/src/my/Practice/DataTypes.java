package my.Practice;

public class DataTypes {
	byte by;short sh;int i;long l;
	float f;double d;
	void valueAssinging() {
//		DataTypes dt=new DataTypes();
		by=127;
		sh=32767;
		i=2345678;
		l=63548732979L;
		f=45.75837F;
		d=546.7564348758743;
	}
	static void valuePrinting() {

		DataTypes dt=new DataTypes();
		dt.valueAssinging();
		System.out.println(dt.by);
		System.out.println(dt.sh);
		System.out.println(dt.i);
		System.out.println(dt.l);
		System.out.println(dt.f);
		System.out.println(dt.d);
		
	}
	public static void main(String[] args) {
		valuePrinting();
	}

}
