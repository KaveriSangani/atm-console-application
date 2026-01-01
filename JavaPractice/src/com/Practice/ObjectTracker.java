package com.Practice;

public class ObjectTracker {
	static int count=0;
//	ObjectTracker(){
//		count++;
//	}
	void showCount() {
		System.out.println(ObjectTracker.count);
	}
	public static void main(String args[]) {
		ObjectTracker ot=new ObjectTracker();
		ObjectTracker ot1=new ObjectTracker();
		ObjectTracker ot2=new ObjectTracker();
		ot1.count=10;
//		System.out.println(ot2.count);]/
	}
}
