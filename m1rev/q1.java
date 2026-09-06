// disp stud details 

import java.util.*;

class GetData{
	String name; 
	int age;
	double cgpa; 
	
	void getData() { 
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter name: ");
		name = sc.nextLine();
		
		System.out.println("enter age: ");
		age = sc.nextInt(); 
		
		System.out.println("enter cgpa: ");
		cgpa = sc.nextDouble(); 
	}
}

class Display{
	
	void displayData(GetData student) {
		System.out.println("Student details: ");
		System.out.println("name: " + student.name);
		System.out.println("age: " + student.age);
		System.out.println("cgpa: " + student.cgpa);
	}
	
}

public class q1{
	public static void main(String[] args) {
		GetData student = new GetData();
		Display details = new Display();
		
		student.getData();
		details.displayData(student);
	}
}
