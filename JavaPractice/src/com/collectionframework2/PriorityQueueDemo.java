package com.collectionframework2;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo {

	public static void main(String[] args) {
		Queue<Integer> q=new PriorityQueue<>();
		
//		An unbounded priority queue based on a priority heap.
		
		q.offer(1);
		q.offer(2);
		q.offer(3);
		q.offer(4);
		q.offer(5);
		q.offer(6);
		q.offer(7);
		
		System.out.println(q.peek());
		System.out.println(q.poll());
		System.out.println(q);
	}

}
