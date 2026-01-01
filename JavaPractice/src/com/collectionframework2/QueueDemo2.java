package com.collectionframework2;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo2 {

	public static void main(String[] args) {
		Queue<Integer> q=new LinkedList<>();
		
		q.offer(10);
		q.offer(20);
		q.offer(15);
		q.offer(9);
		q.offer(4);
		q.offer(29);
		
		System.out.println(q.poll());
		System.out.println(q.peek());
		System.out.println(q);
	}
}
