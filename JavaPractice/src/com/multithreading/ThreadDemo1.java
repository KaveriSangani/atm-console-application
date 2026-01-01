package com.multithreading;

public class ThreadDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		ThreadDemo1 t1=new ThreadDemo1();
		t1.hello();
		System.out.println("main method started !");
		System.out.println("Thread info: "+Thread.currentThread());
	}
	void hello() {
		System.out.println("hello method called !");
	}
}
