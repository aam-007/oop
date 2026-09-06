// days of the week

import java.util.*;

class GetData {

    int num;

    void getData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day number (1-7): ");
        num = sc.nextInt();
    }
}

class Day {

    void day(GetData data) {

        switch (data.num) {

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("Sunday");
                break;

            default:
                System.out.println("Invalid day number");
        }
    }
}

public class q4 {

    public static void main(String[] args) {

        GetData g = new GetData();
        Day d = new Day();

        g.getData();
        d.day(g);
    }
}