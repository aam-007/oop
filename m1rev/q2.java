// compare nums; 

import java.util.*;


class GetDetails{
	int num1;
	int num2; 
	
	void getDetails() {
		Scanner sc = new Scanner(System.in); // creating scanner obj "sc"
		System.out.println("Enter num1: ");
		num1 = sc.nextInt();
		
		System.out.println("Enter num2: ");
		num2 = sc.nextInt(); 
		
	}
}

class Compare{
	void compare(GetDetails data) {
		if (data.num1 > data.num2) {
			System.out.println(data.num1 + " greater than " + data.num2);
		}
		
		else if (data.num2 > data.num1) {
			System.out.println(data.num2 + " greater than " + data.num1);
		}
		
		else {
			System.out.println(data.num1 + " == " + data.num2);
		}
	}
}

public class q2 {
	public static void main(String[]args) {
		
		GetDetails data = new GetDetails();
		Compare ans = new Compare(); 
		
		data.getDetails(); 
		ans.compare(data);
	}

}
