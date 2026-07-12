import java.util.*;

public class SP_20 {

    public static int product_calculate(int x, int y){
        int product = x*y; 
        return product;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First Digit");
        int a = sc.nextInt();
        System.out.println("Enter Your Second Digit");
        int b = sc.nextInt();

        int product =product_calculate(a, b);
        System.out.println(product);

        sc.close();
    }
}
