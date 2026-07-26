package rev;

class Student{
    public String name;
    public double grade;

    public Student(String n, double g) {
        name = n;
        grade = g; 
    }

    void disp(){
        System.out.println("Name: "+name);
        System.out.println("Grade: "+grade);
    }

    
}



public class studentMgmnt {
    public static void main(String[] args) {
        // create object 
        Student s1 = new Student("Adiya", 70);
        s1.disp();

        
    }
}
