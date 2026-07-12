import java.util.*;
public class Q29 {

    public static void average(int x, int y, int z){
        float Avg = (x+y+z)/3;
        System.out.println("The Average of "+x+" "+y+" "+z+" "+"Is :-- "+Avg);
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First Digit:-");
        int a = sc.nextInt();
        System.out.println("Enter Your Second Digit:-");
        int b = sc.nextInt();
        System.out.println("Enter Your Third Digit:-");
        int c = sc.nextInt();

        average(a,b,c);

        sc.close();
    }
}
