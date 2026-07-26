class add{   // new class "add"
    private int num1;
    private  int num2;

    add(int n1, int n2 ){
        num1 = n1;
        num2 = n2;
    }

    int result(){
        return num1+num2; 
    }
}


public class Constructors {
    public static void main(String[] args) {
        System.out.println("test \n");

        add a = new add( 2, 4);
        int ans = a.result();
        System.out.println(ans);
    }
}
