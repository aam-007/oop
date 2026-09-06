// check leap year

import java.util.Scanner;

class GetData{
	int year;
	
	void getData() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter year: ");
		year = sc.nextInt(); 
	}
}

class LeapCheck{
	void leapCheck(GetData data) {
		if (data.year % 4 == 0) {
			System.out.println("a leap year");
		}
		
		else {
			System.out.println("not one1");
		}
	}
}

public class q3 {

	public static void main(String[] args) {
		
		GetData data = new GetData();
		LeapCheck year = new LeapCheck(); 
		
		data.getData(); 
		year.leapCheck(data);

	}

}
