package com.collectionframework2;

import java.util.Map;
import java.util.WeakHashMap;

class Hello{
	@Override
	public String toString() {
		return "Hello Test";
	}
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize called !!");
	}
}
public class WeakHashmapEx {

	public static void main(String[] args) throws InterruptedException {
		Map<Object,String> map=new WeakHashMap<>();
		Hello h=new Hello();
		map.put(h, "kaveri");
		System.out.println(map);
		
		h=null;
		System.gc();
		Thread.sleep(5000);
		System.out.println(map);
		
		
	}

}



          