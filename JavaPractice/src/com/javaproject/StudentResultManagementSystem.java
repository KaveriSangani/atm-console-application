package com.javaproject;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentResultManagementSystem {
	static Scanner sc=new Scanner(System.in); 
	static ArrayList<Student> students=new ArrayList<>();
	public static void main(String[] args) {
		while(true) {
			 System.out.println("*******STUDENT RESULT SYSTEM*******");
			 System.out.println("1. Add Students");
			 System.out.println("2. Enter Marks");
			 System.out.println("3. Calculate & Display Results");
			 System.out.println("4. Exit");
			 System.out.println("Enter Choice");
			 int choice=sc.nextInt();
			 switch(choice) {
			 case 1:
				 addStudent();break;
			 case 2:
				 enterMarks(); break;
			 case 3:
				 calculateAndShowResult(); break;
			 case 4:
				 System.out.println("Thank You");
				 System.exit(0);
			 default: 
				 System.out.println("Invalid Choice");
			 }
		}

	}
	static void addStudent() {
		sc.nextLine();
		System.out.println("Enter Student Name");
		String name=sc.nextLine();
		
		System.out.println("Enter Roll Number");
		int rollNo=sc.nextInt();
		sc.nextLine();
		
		Student s=new Student(name,rollNo);
		students.add(s);
		System.out.println("Student Added");
	}
	static void enterMarks() {
		
		    if (students.isEmpty()) {
		        System.out.println("❌ No students added yet. Please add a student first (Choose option 1).");
		        return;
		    }

		    System.out.print("Enter roll number: ");
		    int roll = sc.nextInt();
		    sc.nextLine(); // clear buffer

		    Student target = null;
		    for (Student s : students) {
		        if (s.getRollNumber() == roll) {
		            target = s;
		            break;
		        }
		    }

		    if (target == null) {
		        System.out.println("❌ Invalid roll no (not found).");
		        System.out.print("Existing rolls: ");
		        for (Student s : students) System.out.print(s.getRollNumber() + " ");
		        System.out.println();
		        return;
		    }

		    int[] m = new int[5];
		    for (int i = 0; i < 5; i++) {
		        System.out.print("Enter marks of subject " + (i + 1) + ": ");
		        m[i] = sc.nextInt();
		        sc.nextLine(); // consume newline after each number
		    }

		    target.setMarks(m);
		    System.out.println("✅ Marks saved for roll " + roll);
		

	}
	static void calculateAndShowResult() {
		  if (students.isEmpty()) {
		        System.out.println("❌ No students added yet. Please add a student first (Choose option 1).");
		        return;
		    }

		    System.out.print("Enter roll number: ");
		    int roll = sc.nextInt();
		    sc.nextLine();

		    for (Student s: students) {
		        if (s.getRollNumber() == roll) {
		            StudentResult sr = new StudentResult();
		            sr.calculateResult(s);
		            return;
		        }
		    }
		    System.out.println("❌ Student Not Found!");
	}
}
