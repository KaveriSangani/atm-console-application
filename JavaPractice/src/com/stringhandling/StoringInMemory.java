package com.stringhandling;

public class StoringInMemory {

	public static void main(String[] args) {
//		1 object created in SCP
		String s1 = "valli"; // String literal -->SCP: String Constant Pool

//		2 Object created : 1 is in SCP + 1 is in Heap
		String s2 = new String("valli"); // String with object : Heap memory
		
		String s3="Kaveri"; //1 obj is created in scp
		
		String s4=new String("Kaveri"); //1 object only created in heap in scp already having kaveri so it doesn't create it
		
		String s5="valli"; //it's not store again bcz it's alredy have in scp but it changes the reference to s5
		
		String s6=new String("valli");// it create the new object in heap it already exists but creats again
		
		

	}

}
