package com.collectionframework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class StudentComparator {
	public static void main(String args[]) {
		StudentCom s1=new StudentCom(105,"ishu",99.5,21);
		
		List<StudentCom> sc=new ArrayList<>();
		sc.add(s1);
		sc.add(new StudentCom(116,"pallavi",78.6,23));
		sc.add(new StudentCom(103,"ravi",83.6,25));
		sc.add(new StudentCom(112,"kumar",82.2,21));
		sc.add(new StudentCom(101,"shruthi",92.7,22));
		
		Comparator<StudentCom> c=new Comparator<StudentCom>(){

			@Override
			public int compare(StudentCom o1, StudentCom o2) {
				if(o1.marks<o2.marks) {
					return -1;
				}
				else if(o1.marks>o2.marks) {
					return 1;
				}
				else {
					return 0;
				}
				
			}

			
		};
		
		Collections.sort(sc,c);
		for(StudentCom s:sc) {
			System.out.println(s);
		}
	}
}
