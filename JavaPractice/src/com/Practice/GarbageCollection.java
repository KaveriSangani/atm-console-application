package com.Practice;

public class GarbageCollection {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finilize method called !");
		super.finalize();
	}
	static void method1(){
		int a=5;
	}
	public static void main(String[] args) {
		new GarbageCollection().method1();
		GarbageCollection gc1=new GarbageCollection();
		GarbageCollection gc2=new GarbageCollection();
		GarbageCollection gc3=new GarbageCollection();
		GarbageCollection gc4=new GarbageCollection();
		GarbageCollection gc5=new GarbageCollection();
		gc2=null;
		
		System.out.println(gc1);
		System.out.println(gc2);
		System.out.println(gc3);
		gc5=gc1;
		System.gc();
		System.out.println(gc4);
		System.out.println(gc5);
		

	}

}
//first values
//com.Practice.GarbageCollection@36baf30c
//com.Practice.GarbageCollection@7a81197d
//com.Practice.GarbageCollection@5ca881b5
//com.Practice.GarbageCollection@24d46ca6
//com.Practice.GarbageCollection@4517d9a3

//when did null to gc2
//com.Practice.GarbageCollection@36baf30c
//null
//com.Practice.GarbageCollection@7a81197d
//com.Practice.GarbageCollection@5ca881b5
//com.Practice.GarbageCollection@24d46ca6