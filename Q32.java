import java.util.*;
public class Q32 {
    public static void circumference(int a){
        double Ans = 2*(3.14*a);
        System.out.println("The Circumference Of Circle Is :- "+Ans);
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Radius");
        int r = sc.nextInt();

        circumference(r);
        sc.close();
    }
}
