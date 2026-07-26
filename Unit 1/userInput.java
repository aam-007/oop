import java.util.Scanner; 


class details{

    String name;
    int age;

    public details(String n, int a) {
        name =n;
        age = a;
    }

    public void disp(){
        System.out.println("Name is: "+name);
        System.out.println("Age is: "+age);

    }
    

}
public class userInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter name: ");
        String name = scanner.next();

        System.out.println("Enter age: ");
        int age = scanner.nextInt();

        details d1 = new details(name, age);
        d1.disp();
        scanner.close();

        // calling from Constructors.java 
        add a1 = new add(age, age);
        System.out.println(a1.result()) ; 
    }
}
