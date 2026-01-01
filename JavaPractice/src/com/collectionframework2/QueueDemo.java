package com.collectionframework2;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
	public static void main(String args[]) {
		System.out.println("main method started !!");
		
		Queue<Integer> q=new LinkedList<>();
		q.add(10);
		q.add(40);
		q.add(50);
		q.add(30);
		q.add(20);
		q.add(78);

//		Retrieves and removes the head of this queue. This method differs from poll() 
//		only in that it throws an exception if this queue is empty.
		System.out.println(q.remove());//10
		System.out.println(q.element());//40
		System.out.println(q);
	}
	
}
