package com.collectionframework;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;


public class ListDemo11 {

	public static void main(String[] args) throws InterruptedException {
//		List<Integer> l=new ArrayList<>();
		List<Integer> l=new CopyOnWriteArrayList();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(50);
		
//		for(Integer l1:l) {
//			System.out.println(l1);
//			l.add(60); 
//		}
		
		
		
		
		Iterator itr=l.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
			l.add(60);
		}
		
		
		
//		int temp=l.size();
//		for(int i=0;i<temp+1;i++) {
//			System.out.println(l.get(i));
//				l.add(60);
//			
//			Thread.sleep(300);
//		}
		
		
		
//		System.out.println("**********");
//		for(int i=0;i<l.size();i++) {
//			System.out.println(l.get(i));
//			if(l.size()==4) {
//				l.add(60);
//			}
//			
//			Thread.sleep(300);
//		}
		System.out.println(l);
		
	}

}
