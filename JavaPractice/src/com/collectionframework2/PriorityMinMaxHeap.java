package com.collectionframework2;

import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityMinMaxHeap {

	public static void main(String[] args) {
		PriorityQueue<Integer> maxHeap=new PriorityQueue<>(Comparator.reverseOrder());
		maxHeap.add(10);
		maxHeap.add(5);
		maxHeap.add(20);
		maxHeap.add(1);
		
		while(!maxHeap.isEmpty()) {
			System.out.print(maxHeap.poll()+" ");
		}
		
		System.out.println("***********");
		PriorityQueue<Integer> minHeap=new PriorityQueue<>();
		minHeap.add(10);
		minHeap.add(5);
		minHeap.add(20);
		minHeap.add(1);
		
		while(!minHeap.isEmpty()) {
			System.out.print(minHeap.poll()+" ");
		}
	}

}
