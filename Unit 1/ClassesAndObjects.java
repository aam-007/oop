class Student{
    // Instance variables (also called fields)
    // Every Student object gets its own copy.

    String name;
    int age;
    double marks;

    // A method belongs to the object.
    // Methods define the behavior of the object.

    void display(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);


    }
}

class Calc{

    int num1;
    int num2; 

    int add(){
        return num1+num2; 
    }
}

public class ClassesAndObjects {
    public static void main(String[] args) {
        // create object
        Student s1 = new Student();

        // asign values;
        s1.name = "AM";
        s1.age = 19;
        s1.marks = 89.8; 

        s1.display();

        // another object

        Student s2 = new Student();
        s2.name = "Rahul";
        s2.age = 20;
        s2.marks = 84.2;

        s2.display();

        System.out.println("\n");

        Calc a = new Calc();

        a.num1 = 90;
        a.num2 = 20;

        int ans = a.add(); 
        System.out.println(ans);
    }
}
