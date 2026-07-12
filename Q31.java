import java.util.*;
public class Q31 {
    public static void greter(int a, int b){
        if(a>b){
            System.out.println(a+" Is Greter Then "+b);
        }else{
            System.out.println(b+" Is Greter Then "+a);
        }
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First Digit :-- ");
        int x = sc.nextInt();
        System.out.println("Enter Your Second Digit :--");
        int y = sc.nextInt();

        greter(x,y);
        sc.close();
    }
}
