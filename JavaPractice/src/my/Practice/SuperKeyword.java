package my.Practice;

public class SuperKeyword {
	String sname;
	String sid;
	String branch;
	int marks;
//	SuperKeyword(){
//		System.out.println("no aru con are called from parent");
//		display();
//	}
	SuperKeyword(String sname,String branch,int mark){
		System.out.println("3 arg constructor from parent");
		this.sname=sname;
		this.branch=branch;
		marks=mark;
	}
	SuperKeyword(String sid,String branch){
		this.sid=sid;
		this.branch=branch;
	}
	public static void main(String[] args) {
		System.out.println("the parent method is called ");
//		SuperKeyword s=new SuperKeyword();
//		s.display();
//		SuperKeyword s1=new SuperKeyword("manju",99);
//		s1.display();
//		SuperKeyword s2=new SuperKeyword("manju","21A21A");
//		s2.display();

	}
//	void display() {
//		
//		System.out.println("name of the student :"+sname);
//		System.out.println("id os the student :"+sid);
//		System.out.println("branch of the student :"+branch);
//		System.out.println("marks of the student :"+marks);
//		System.out.println("******************");
//
//  }
}
class Super extends SuperKeyword{
	String name;
	String id;
	int Per;
//	Super(){
//		System.out.println("no arg constructor from child");
//	}
	Super(String name,String id,int Per){
		super("vallil","cse",100);
		System.out.println("this 3 arg from child");
		this.name=name;
		this.id=id;
		this.Per=Per;
	}
	public static void main(String args[]) {
//		Super s=new Super();
//		s.display();
		Super s1=new Super("manju","21a",99);
		s1.display();
	}
void display() {
		
		System.out.println("name of the student :"+sname);
		System.out.println("id os the student :"+sid);
		System.out.println("branch of the student :"+branch);
		System.out.println("marks of the student :"+marks);
		System.out.println("******************");
	}
}
